package com.example.footballfieldbooking;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.footballfieldbooking.models.Pitch;

public class PitchDetailActivity extends AppCompatActivity {

    private TextView tvName, tvLocation, tvPrice, tvDescription;
    private Pitch pitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pitch_detail);

        pitch = (Pitch) getIntent().getSerializableExtra("PITCH_DATA");

        tvName = findViewById(R.id.tvDetailName);
        tvLocation = findViewById(R.id.tvDetailLocation);
        tvPrice = findViewById(R.id.tvDetailPrice);
        tvDescription = findViewById(R.id.tvDetailDescription);

        if (pitch != null) {
            tvName.setText(pitch.getName());
            tvLocation.setText(pitch.getLocation());
            tvPrice.setText("OMR " + pitch.getHourlyRate() + "/hr");
            tvDescription.setText(pitch.getDescription());
        }

        ImageButton btnBack = findViewById(R.id.btnDetailBack);
        Button btnBookNow = findViewById(R.id.btnBookNow);

        btnBack.setOnClickListener(v -> finish());
        btnBookNow.setOnClickListener(v -> {
            Intent intent = new Intent(this, BookingActivity.class);
            intent.putExtra("PITCH_DATA", pitch);
            startActivity(intent);
        });
    }
}
