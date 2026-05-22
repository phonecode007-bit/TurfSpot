package com.example.footballfieldbooking;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.footballfieldbooking.adapters.PitchAdminAdapter;
import com.example.footballfieldbooking.models.Pitch;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class AdminHomeActivity extends AppCompatActivity {

    private RecyclerView rvPitches;
    private PitchAdminAdapter adapter;
    private List<Pitch> pitchList;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);

        mDatabase = FirebaseDatabase.getInstance().getReference("Pitches");
        rvPitches = findViewById(R.id.rvAdminPitches);
        rvPitches.setLayoutManager(new LinearLayoutManager(this));
        pitchList = new ArrayList<>();
        adapter = new PitchAdminAdapter(pitchList, this);
        rvPitches.setAdapter(adapter);

        FloatingActionButton fabAddPitch = findViewById(R.id.fabAddPitch);
        ImageButton btnLogout = findViewById(R.id.btnLogoutAdmin);

        fabAddPitch.setOnClickListener(v -> {
            startActivity(new Intent(AdminHomeActivity.this, AdminAddPitchActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(AdminHomeActivity.this, MainActivity.class));
            finishAffinity();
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
