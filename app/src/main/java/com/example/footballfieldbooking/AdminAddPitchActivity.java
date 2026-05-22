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

    private EditText etName, etLocation, etRate, etDescription;
    private Button btnSave;
    private DatabaseReference mDatabase;
    private Pitch existingPitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_add_pitch);

        mDatabase = FirebaseDatabase.getInstance().getReference("Pitches");

        etName = findViewById(R.id.etAdminPitchName);
        etLocation = findViewById(R.id.etAdminPitchLocation);
        etRate = findViewById(R.id.etAdminPitchRate);
        etDescription = findViewById(R.id.etAdminPitchDescription);
        btnSave = findViewById(R.id.btnAdminSavePitch);
        Button btnReset = findViewById(R.id.btnAdminResetPitch);

        // Check if we are editing
        existingPitch = (Pitch) getIntent().getSerializableExtra("PITCH_DATA");
        if (existingPitch != null) {
            etName.setText(existingPitch.getName());
            etLocation.setText(existingPitch.getLocation());
            etRate.setText(String.valueOf(existingPitch.getHourlyRate()));
            etDescription.setText(existingPitch.getDescription());
            btnSave.setText("Update Pitch");
        }

        btnSave.setOnClickListener(v -> savePitch());
        btnReset.setOnClickListener(v -> {
            etName.setText("");
            etLocation.setText("");
            etRate.setText("");
            etDescription.setText("");
        });
    }

    private void savePitch() {
        String name = etName.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String rateStr = etRate.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(location) || TextUtils.isEmpty(rateStr)) {
            Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double rate = Double.parseDouble(rateStr);
        String id;
        
        if (existingPitch != null) {
            id = existingPitch.getId();
        } else {
            id = mDatabase.push().getKey();
        }

        Pitch pitch = new Pitch(id, name, location, rate, description);

        if (id != null) {
            mDatabase.child(id).setValue(pitch)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(this, "Pitch saved successfully", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        }
    }
}
