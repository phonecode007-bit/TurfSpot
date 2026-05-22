package com.example.footballfieldbooking.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.footballfieldbooking.R;
import com.example.footballfieldbooking.models.Booking;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;
import java.util.Locale;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    private List<Booking> bookingList;

    public BookingAdapter(List<Booking> bookingList) {
        this.bookingList = bookingList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking booking = bookingList.get(position);
        holder.tvPitchName.setText(booking.getPitchName());
        holder.tvStatus.setText(booking.getStatus());
        holder.tvDate.setText(String.format("Date: %s | %s (%d hrs)", booking.getDate(), booking.getStartTime(), booking.getDurationHours()));
        holder.tvTotal.setText(String.format(Locale.getDefault(), "Total: OMR %.2f", booking.getTotalAmount()));

        holder.btnDelete.setOnClickListener(v -> {
            FirebaseDatabase.getInstance().getReference("Bookings")
                    .child(booking.getId()).removeValue()
                    .addOnSuccessListener(aVoid -> Toast.makeText(v.getContext(), "Booking cancelled", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e -> Toast.makeText(v.getContext(), "Failed to cancel: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvPitchName, tvStatus, tvDate, tvTotal;
        ImageButton btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPitchName = itemView.findViewById(R.id.tvBookingPitchName);
            tvStatus = itemView.findViewById(R.id.tvBookingStatus);
            tvDate = itemView.findViewById(R.id.tvBookingDate);
            tvTotal = itemView.findViewById(R.id.tvBookingTotal);
            btnDelete = itemView.findViewById(R.id.btnDeleteBooking);
        }
    }
}
