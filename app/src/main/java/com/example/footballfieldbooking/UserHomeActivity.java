package com.example.footballfieldbooking;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.footballfieldbooking.adapters.PitchAdapter;
import com.example.footballfieldbooking.models.Pitch;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class UserHomeActivity extends AppCompatActivity {

    private RecyclerView rvPitches;
    private PitchAdapter adapter;
    private List<Pitch> pitchList;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_home);

        mDatabase = FirebaseDatabase.getInstance().getReference("Pitches");
        rvPitches = findViewById(R.id.rvPitches);
        rvPitches.setLayoutManager(new LinearLayoutManager(this));
        pitchList = new ArrayList<>();
        adapter = new PitchAdapter(pitchList, this);
        rvPitches.setAdapter(adapter);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_bookings) {
                startActivity(new Intent(this, UserBookingsActivity.class));
                return true;
            }
            return true;
        });

        fetchPitches();
    }

    private void fetchPitches() {
        mDatabase.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                pitchList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Pitch pitch = dataSnapshot.getValue(Pitch.class);
                    pitchList.add(pitch);
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Handle error
            }
        });
    }
}
