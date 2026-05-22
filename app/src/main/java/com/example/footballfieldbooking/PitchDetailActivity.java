package com.example.footballfieldbooking;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.footballfieldbooking.models.Pitch;
public class PitchDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pitch_detail);
        Pitch pitch = (Pitch) getIntent().getSerializableExtra("PITCH_DATA");
        if (pitch != null) {
            ((TextView)findViewById(R.id.tvDetailName)).setText(pitch.getName());
            ((TextView)findViewById(R.id.tvDetailLocation)).setText(pitch.getLocation());
            ((TextView)findViewById(R.id.tvDetailPrice)).setText("OMR " + pitch.getHourlyRate() + "/hr");
            ((TextView)findViewById(R.id.tvDetailDescription)).setText(pitch.getDescription());
        }
        findViewById(R.id.btnDetailBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnBookNow).setOnClickListener(v -> {
            Intent intent = new Intent(this, BookingActivity.class);
            intent.putExtra("PITCH_DATA", pitch);
            startActivity(intent);
        });
    }
}