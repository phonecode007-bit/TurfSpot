package com.example.footballfieldbooking.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.footballfieldbooking.PitchDetailActivity;
import com.example.footballfieldbooking.R;
import com.example.footballfieldbooking.models.Pitch;

import java.util.List;

public class PitchAdapter extends RecyclerView.Adapter<PitchAdapter.ViewHolder> {

    private List<Pitch> pitchList;
    private Context context;

    public PitchAdapter(List<Pitch> pitchList, Context context) {
        this.pitchList = pitchList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pitch, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pitch pitch = pitchList.get(position);
        holder.tvName.setText(pitch.getName());
        holder.tvLocation.setText(pitch.getLocation());
        holder.tvPrice.setText("OMR " + pitch.getHourlyRate() + "/hr");

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PitchDetailActivity.class);
            intent.putExtra("PITCH_DATA", pitch);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return pitchList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLocation, tvPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvPitchName);
            tvLocation = itemView.findViewById(R.id.tvPitchLocation);
            tvPrice = itemView.findViewById(R.id.tvPitchPrice);
        }
    }
}
