package com.example.arplacementapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Spinner drillSpinner;
    private Button viewDetailsButton;
    private Button startArButton;
    private String selectedDrill;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        drillSpinner = findViewById(R.id.drillSpinner);
        viewDetailsButton = findViewById(R.id.viewDetailsButton);
        startArButton = findViewById(R.id.startArButton);

        // Prepare drill data
        List<String> drills = new ArrayList<>();
        drills.add("Drill 1 (Cordless)");
        drills.add("Drill 2 (Hammer)");
        drills.add("Drill 3 (Impact)");

        // Create an ArrayAdapter for the spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, drills);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        drillSpinner.setAdapter(adapter);

        // Set listener for spinner item selection
        drillSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedDrill = parent.getItemAtPosition(position).toString();
                Toast.makeText(MainActivity.this, "Selected: " + selectedDrill, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });

        // Set listener for "View Drill Details" button
        viewDetailsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedDrill != null) {
                    Intent intent = new Intent(MainActivity.this, DrillDetailActivity.class);
                    intent.putExtra("drillName", selectedDrill);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "Please select a drill first", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Set listener for "Start AR Drill" button
        startArButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedDrill != null) {
                    Intent intent = new Intent(MainActivity.this, ArViewActivity.class);
                    intent.putExtra("drillName", selectedDrill); // Pass selected drill name to AR activity
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "Please select a drill first", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
