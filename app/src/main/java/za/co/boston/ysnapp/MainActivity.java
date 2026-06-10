package za.co.boston.ysnapp;
import android.widget.ProgressBar;
import android.widget.TextView;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind screens
        TextView txtEvents = findViewById(R.id.txtEvents);
        TextView txtRegistrations = findViewById(R.id.txtRegistrations);
        ProgressBar progressCapacity = findViewById(R.id.progressCapacity);
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

}
}