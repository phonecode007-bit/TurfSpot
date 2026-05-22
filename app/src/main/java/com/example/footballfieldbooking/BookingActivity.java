package com.example.footballfieldbooking;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.footballfieldbooking.models.Booking;
import com.example.footballfieldbooking.models.Model;
import com.example.footballfieldbooking.models.Pitch;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;
import java.util.Locale;

public class BookingActivity extends AppCompatActivity {

    private TextView tvDate, tvStartTime, tvSubtotal, tvDiscount, tvTotal, tvSubtotalLabel;
    private EditText etDuration;
    private Button btnConfirm;
    private Pitch pitch;
    private Calendar calendar;
    private Model calculationModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        pitch = (Pitch) getIntent().getSerializableExtra("PITCH_DATA");
        calendar = Calendar.getInstance();
        calculationModel = new Model();

        tvDate = findViewById(R.id.btnSelectDate);
        tvStartTime = findViewById(R.id.tvStartTime);
        etDuration = findViewById(R.id.etDuration);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvDiscount = findViewById(R.id.tvDiscount);
        tvTotal = findViewById(R.id.tvTotal);
        tvSubtotalLabel = findViewById(R.id.tvSubtotalLabel);
        btnConfirm = findViewById(R.id.btnConfirmBooking);

        tvDate.setOnClickListener(v -> showDatePicker());
        tvStartTime.setOnClickListener(v -> showTimePicker());

        etDuration.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculatePrice();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnConfirm.setOnClickListener(v -> confirmBooking());

        calculatePrice();
    }

    private void showDatePicker() {
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, month);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            tvDate.setText(String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, month + 1, year));
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void showTimePicker() {
        new TimePickerDialog(this, (view, hourOfDay, minute) -> {
            calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
            calendar.set(Calendar.MINUTE, minute);
            tvStartTime.setText(String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute));
        }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
    }

    private void calculatePrice() {
        if (pitch == null) return;

        String durationStr = etDuration.getText().toString();
        int duration = 0;
        if (!durationStr.isEmpty()) {
            duration = Integer.parseInt(durationStr);
        }

        double total = calculationModel.calculateBookingTotal(pitch.getHourlyRate(), duration);
        double subtotal = duration * pitch.getHourlyRate();
        double discount = subtotal - total; // Since Model is simple right now, this will be 0

        tvSubtotalLabel.setText("Subtotal (" + duration + " hrs x OMR " + pitch.getHourlyRate() + ")");
        tvSubtotal.setText(String.format(Locale.getDefault(), "OMR %.2f", subtotal));
        tvDiscount.setText(String.format(Locale.getDefault(), "-OMR %.2f", discount));
        tvTotal.setText(String.format(Locale.getDefault(), "OMR %.2f", total));
    }

    private void confirmBooking() {
        String date = tvDate.getText().toString();
        String startTime = tvStartTime.getText().toString();
        String durationStr = etDuration.getText().toString();

        if (date.contains("select") || startTime.contains("Time") || durationStr.isEmpty()) {
            Toast.makeText(this, "Please complete all details", Toast.LENGTH_SHORT).show();
            return;
        }

        int duration = Integer.parseInt(durationStr);
        double total = calculationModel.calculateBookingTotal(pitch.getHourlyRate(), duration);

        String userId = FirebaseAuth.getInstance().getUid();
        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference("Bookings");
        String bookingId = mDatabase.push().getKey();

        Booking booking = new Booking(bookingId, userId, pitch.getId(), pitch.getName(), date, startTime, duration, total, "Confirmed");

        if (bookingId != null) {
            mDatabase.child(bookingId).setValue(booking)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(this, "Booking confirmed!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        }
    }
}
