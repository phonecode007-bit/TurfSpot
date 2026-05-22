package com.example.footballfieldbooking;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.footballfieldbooking.models.Booking;
import com.example.footballfieldbooking.models.Model;
import com.example.footballfieldbooking.models.Pitch;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import java.util.Calendar;
import java.util.Locale;
public class BookingActivity extends AppCompatActivity {
    private TextView tvDate, tvStartTime, tvSub, tvDisc, tvTot;
    private EditText etDur;
    private Pitch pitch;
    private Model model;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);
        pitch = (Pitch) getIntent().getSerializableExtra("PITCH_DATA");
        model = new Model();
        tvDate = findViewById(R.id.btnSelectDate); tvStartTime = findViewById(R.id.tvStartTime);
        etDur = findViewById(R.id.etDuration); tvSub = findViewById(R.id.tvSubtotal);
        tvDisc = findViewById(R.id.tvDiscount); tvTot = findViewById(R.id.tvTotal);
        tvDate.setOnClickListener(v -> showDate());
        tvStartTime.setOnClickListener(v -> showTime());
        etDur.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { updatePrice(); }
            @Override public void afterTextChanged(Editable s) {}
        });
        findViewById(R.id.btnConfirmBooking).setOnClickListener(v -> confirm());
        updatePrice();
    }
    private void showDate() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (v, y, m, d) -> tvDate.setText(d + "/" + (m + 1) + "/" + y), c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }
    private void showTime() {
        Calendar c = Calendar.getInstance();
        new TimePickerDialog(this, (v, h, m) -> tvStartTime.setText(String.format(Locale.getDefault(), "%02d:%02d", h, m)), c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
    }
    private void updatePrice() {
        if (pitch == null) return;
        int dur = etDur.getText().toString().isEmpty() ? 0 : Integer.parseInt(etDur.getText().toString());
        double tot = model.calculateBookingTotal(pitch.getHourlyRate(), dur);
        double sub = dur * pitch.getHourlyRate();
        tvSub.setText(String.format(Locale.getDefault(), "OMR %.2f", sub));
        tvDisc.setText(String.format(Locale.getDefault(), "-OMR %.2f", sub - tot));
        tvTot.setText(String.format(Locale.getDefault(), "OMR %.2f", tot));
    }
    private void confirm() {
        String d = tvDate.getText().toString(), t = tvStartTime.getText().toString(), du = etDur.getText().toString();
        if (d.contains("click") || t.contains("Select") || du.isEmpty()) {
            Toast.makeText(this, "Incomplete", Toast.LENGTH_SHORT).show(); return;
        }
        String bid = FirebaseDatabase.getInstance().getReference("Bookings").push().getKey();
        double finalPrice = model.calculateBookingTotal(pitch.getHourlyRate(), Integer.parseInt(du));
        Booking b = new Booking(bid, FirebaseAuth.getInstance().getUid(), pitch.getId(), pitch.getName(), d, t, Integer.parseInt(du), finalPrice, "Confirmed");
        if (bid != null) FirebaseDatabase.getInstance().getReference("Bookings").child(bid).setValue(b).addOnSuccessListener(aVoid -> finish());
    }
}