package za.co.boston.ysnapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import za.co.boston.ysnapp.database.DatabaseManager;
import za.co.boston.ysnapp.models.Participant;
import za.co.boston.ysnapp.adapters.ParticipantAdapter;

public class RegistrationActivity extends AppCompatActivity {

    private TextView txtEventTitle, txtEventVenue, txtEventCapacity;
    private ProgressBar progressCapacity;
    private RecyclerView recyclerParticipants;

    private DatabaseManager dbManager;
    private int eventId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        // Bind dashboard views
        txtEventTitle = findViewById(R.id.txtEventTitle);
        txtEventVenue = findViewById(R.id.txtEventVenue);
        txtEventCapacity = findViewById(R.id.txtEventCapacity);
        progressCapacity = findViewById(R.id.progressCapacity);
        recyclerParticipants = findViewById(R.id.recyclerParticipants);

        dbManager = new DatabaseManager(this);

        eventId = getIntent().getIntExtra("eventId", -1);

        if (eventId != -1) {
            loadParticipants(eventId);
        } else {
            Toast.makeText(this, "No event selected", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadParticipants(int eventId) {
        List<Participant> participants = dbManager.getParticipantsByEvent(eventId);
        recyclerParticipants.setAdapter(new ParticipantAdapter(participants));

        int capacity = dbManager.getAllEvents()
                .stream()
                .filter(e -> e.getEventId() == eventId)
                .findFirst()
                .map(e -> e.getCapacity())
                .orElse(0);

        int registered = participants.size();
        txtEventCapacity.setText(registered + " / " + capacity + " registered");
        progressCapacity.setProgress((int) ((registered * 100.0) / capacity));
    }
}
