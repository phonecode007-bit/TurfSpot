package com.example.footballfieldbooking;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.footballfieldbooking.adapters.PitchAdminAdapter;
import com.example.footballfieldbooking.models.Pitch;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;
public class AdminHomeActivity extends AppCompatActivity {
    private List<Pitch> pitchList;
    private PitchAdminAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);
        RecyclerView rv = findViewById(R.id.rvAdminPitches);
        rv.setLayoutManager(new LinearLayoutManager(this));
        pitchList = new ArrayList<>();
        adapter = new PitchAdminAdapter(pitchList, this);
        rv.setAdapter(adapter);
        findViewById(R.id.fabAddPitch).setOnClickListener(v -> startActivity(new Intent(this, AdminAddPitchActivity.class)));
        findViewById(R.id.btnLogoutAdmin).setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, MainActivity.class));
            finishAffinity();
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