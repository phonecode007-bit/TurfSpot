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
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;
public class UserHomeActivity extends AppCompatActivity {
    private List<Pitch> pitchList;
    private PitchAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_home);
        RecyclerView rv = findViewById(R.id.rvPitches);
        rv.setLayoutManager(new LinearLayoutManager(this));
        pitchList = new ArrayList<>();
        adapter = new PitchAdapter(pitchList, this);
        rv.setAdapter(adapter);

        findViewById(R.id.btnLogoutUser).setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, MainActivity.class));
            finishAffinity();
        });

        BottomNavigationView nav = findViewById(R.id.bottomNavigation);
        nav.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_bookings) startActivity(new Intent(this, UserBookingsActivity.class));
            return true;
        });
        FirebaseDatabase.getInstance().getReference("Pitches").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                pitchList.clear();
                for (DataSnapshot ds : snapshot.getChildren()) pitchList.add(ds.getValue(Pitch.class));
                adapter.notifyDataSetChanged();
            }
            @Override public void onCancelled(@NonNull DatabaseError error) {}
        });
    }
}