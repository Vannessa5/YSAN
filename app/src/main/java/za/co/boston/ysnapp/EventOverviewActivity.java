package za.co.boston.ysnapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import za.co.boston.ysnapp.database.DatabaseManager;
import za.co.boston.ysnapp.models.Event;
import za.co.boston.ysnapp.adapters.EventAdapter;

public class EventOverviewActivity extends AppCompatActivity {

    private TextView txtEvents, txtRegistrations;
    private ProgressBar progressCapacity;
    private RecyclerView recyclerView;
    private DatabaseManager dbManager;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_overview);

        // Bind views
        txtEvents = findViewById(R.id.txtEvents);
        txtRegistrations = findViewById(R.id.txtRegistrations);
        progressCapacity = findViewById(R.id.progressCapacity);
        recyclerView = findViewById(R.id.recyclerView);

        dbManager = new DatabaseManager(this);

        // Load events
        List<Event> events = dbManager.getAllEvents();
        txtEvents.setText(String.valueOf(events.size()));
        txtRegistrations.setText(String.valueOf(dbManager.getAllEvents()));

        // Example: capacity usage
        txtEvents.setText(String.valueOf(events.size()));
        txtRegistrations.setText(String.valueOf(dbManager.getTotalRegistrations()));

        int totalCapacity = dbManager.getTotalCapacity();
        int totalRegistrations = dbManager.getTotalRegistrations();
        if (totalCapacity > 0) {
            int usage = (int) ((totalRegistrations * 100.0) / totalCapacity);
            progressCapacity.setProgress(usage);
        }


        // Setup RecyclerView
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(new EventAdapter(events));
    }
}
