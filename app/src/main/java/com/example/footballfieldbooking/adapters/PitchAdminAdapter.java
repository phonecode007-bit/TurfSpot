package com.example.footballfieldbooking.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.footballfieldbooking.AdminAddPitchActivity;
import com.example.footballfieldbooking.R;
import com.example.footballfieldbooking.models.Pitch;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;

public class PitchAdminAdapter extends RecyclerView.Adapter<PitchAdminAdapter.ViewHolder> {

    private List<Pitch> pitchList;
    private Context context;

    public PitchAdminAdapter(List<Pitch> pitchList, Context context) {
        this.pitchList = pitchList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pitch_admin, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pitch pitch = pitchList.get(position);
        holder.tvName.setText(pitch.getName());
        holder.tvLocation.setText(pitch.getLocation());

        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, AdminAddPitchActivity.class);
            intent.putExtra("PITCH_DATA", pitch);
            context.startActivity(intent);
        });

        holder.btnDelete.setOnClickListener(v -> {
            FirebaseDatabase.getInstance().getReference("Pitches")
                    .child(pitch.getId()).removeValue()
                    .addOnSuccessListener(aVoid -> Toast.makeText(context, "Pitch deleted", Toast.LENGTH_SHORT).show());
        });
    }

    @Override
    public int getItemCount() {
        return pitchList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLocation;
        ImageButton btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvAdminPitchName);
            tvLocation = itemView.findViewById(R.id.tvAdminPitchLocation);
            btnEdit = itemView.findViewById(R.id.btnEditPitch);
            btnDelete = itemView.findViewById(R.id.btnDeletePitch);
        }
    }
}
