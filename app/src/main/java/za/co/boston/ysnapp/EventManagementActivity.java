package za.co.boston.ysnapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import za.co.boston.ysnapp.database.DatabaseManager;
import za.co.boston.ysnapp.models.Event;
import za.co.boston.ysnapp.models.Participant;

public class EventManagementActivity extends AppCompatActivity {

    private RecyclerView recyclerAllEvents, recyclerParticipants;
    private TextView txtEventTitle, txtEventDescription, txtEventDate, txtEventVenue, txtEventRegistration;
    private ProgressBar progressCapacity;
    private Button btnCreateEvent;

    private DatabaseManager dbManager;
    private List<Event> eventList;
    private List<Participant> participantList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_management);

        dbManager = new DatabaseManager(this);

        // Bind UI elements
        recyclerAllEvents = findViewById(R.id.recyclerAllEvents);
        recyclerParticipants = findViewById(R.id.recyclerParticipants);
        txtEventTitle = findViewById(R.id.txtEventTitle);
        txtEventDescription = findViewById(R.id.txtEventDescription);
        txtEventDate = findViewById(R.id.txtEventDate);
        txtEventVenue = findViewById(R.id.txtEventVenue);
        txtEventRegistration = findViewById(R.id.txtEventRegistration);
        progressCapacity = findViewById(R.id.progressCapacity);
        btnCreateEvent = findViewById(R.id.btnCreateEvent);

        // Load events
        loadEvents();

        btnCreateEvent.setOnClickListener(v -> {
            Toast.makeText(this, "Open event creation form", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadEvents() {
        eventList = dbManager.getAllEvents();
        if (eventList == null || eventList.isEmpty()) {
            Toast.makeText(this, "No events found", Toast.LENGTH_SHORT).show();
            return;
        }

        // TODO: Set up RecyclerView adapter for eventList
        // recyclerAllEvents.setAdapter(new EventListAdapter(eventList, this::onEventSelected));
    }

    private void onEventSelected(Event event) {
        txtEventTitle.setText(event.getEventName());
        txtEventDescription.setText(event.getSportsCategory());
        txtEventDate.setText(event.getEventDateTime());
        txtEventVenue.setText(event.getVenue());
        txtEventRegistration.setText(event.getCurrentRegistrations() + " / " + event.getCapacity() + " registered");
        progressCapacity.setProgress((int) ((event.getCurrentRegistrations() * 100.0) / event.getCapacity()));

        participantList = dbManager.getParticipantsByEvent(event.getEventId());
        // TODO: Set up RecyclerView adapter for participantList
        // recyclerParticipants.setAdapter(new ParticipantAdapter(participantList));
    }
}
