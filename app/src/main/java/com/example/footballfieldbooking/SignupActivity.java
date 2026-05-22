package com.example.footballfieldbooking;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.footballfieldbooking.models.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
public class SignupActivity extends AppCompatActivity {
    private EditText etFullName, etEmail, etPassword;
    private FirebaseAuth mAuth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);
        mAuth = FirebaseAuth.getInstance();
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmailSignup);
        etPassword = findViewById(R.id.etPasswordSignup);
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.tvGoToLogin).setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
        findViewById(R.id.btnSignupSubmit).setOnClickListener(v -> registerUser());
    }
    private void registerUser() {
        String name = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email) || TextUtils.isEmpty(pass)) {
            Toast.makeText(this, "All fields required", Toast.LENGTH_SHORT).show(); return;
        }
        mAuth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                String uid = mAuth.getCurrentUser().getUid();
                String role = email.equalsIgnoreCase("admin@turfspot.com") ? "admin" : "user";
                User user = new User(uid, name, email, role);
                FirebaseDatabase.getInstance().getReference("Users").child(uid).setValue(user).addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Success! Please Login.", Toast.LENGTH_SHORT).show();
                    mAuth.signOut();
                    startActivity(new Intent(this, LoginActivity.class));
                    finish();
                });
            } else {
                Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}