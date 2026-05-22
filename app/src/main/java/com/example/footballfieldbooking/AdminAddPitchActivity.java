package com.example.footballfieldbooking;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.footballfieldbooking.models.Pitch;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
public class AdminAddPitchActivity extends AppCompatActivity {
    private EditText etName, etLoc, etRate, etDesc;
    private DatabaseReference mDb;
    private Pitch existingPitch;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_add_pitch);
        mDb = FirebaseDatabase.getInstance().getReference("Pitches");
        etName = findViewById(R.id.etAdminPitchName); etLoc = findViewById(R.id.etAdminPitchLocation);
        etRate = findViewById(R.id.etAdminPitchRate); etDesc = findViewById(R.id.etAdminPitchDescription);
        existingPitch = (Pitch) getIntent().getSerializableExtra("PITCH_DATA");
        if (existingPitch != null) {
            etName.setText(existingPitch.getName()); etLoc.setText(existingPitch.getLocation());
            etRate.setText(String.valueOf(existingPitch.getHourlyRate())); etDesc.setText(existingPitch.getDescription());
            ((Button)findViewById(R.id.btnAdminSavePitch)).setText("Update Pitch");
        }
        findViewById(R.id.btnAdminSavePitch).setOnClickListener(v -> savePitch());
        findViewById(R.id.btnAdminResetPitch).setOnClickListener(v -> {
            etName.setText(""); etLoc.setText(""); etRate.setText(""); etDesc.setText("");
        });
    }
    private void savePitch() {
        String n = etName.getText().toString().trim(), l = etLoc.getText().toString().trim(), r = etRate.getText().toString().trim(), d = etDesc.getText().toString().trim();
        if (TextUtils.isEmpty(n) || TextUtils.isEmpty(l) || TextUtils.isEmpty(r)) {
            Toast.makeText(this, "Required fields empty", Toast.LENGTH_SHORT).show(); return;
        }
        String id = (existingPitch != null) ? existingPitch.getId() : mDb.push().getKey();
        Pitch p = new Pitch(id, n, l, Double.parseDouble(r), d);
        if (id != null) mDb.child(id).setValue(p).addOnSuccessListener(aVoid -> finish());
    }
}