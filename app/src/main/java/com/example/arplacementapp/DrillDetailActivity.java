package com.example.arplacementapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DrillDetailActivity extends AppCompatActivity {

    private ImageView drillImageView;
    private TextView drillNameTextView;
    private TextView drillDescriptionTextView;
    private TextView drillTipsTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_drill_detail);

        // Initialize UI components
        drillImageView = findViewById(R.id.drillImageView);
        drillNameTextView = findViewById(R.id.drillNameTextView);
        drillDescriptionTextView = findViewById(R.id.drillDescriptionTextView);
        drillTipsTextView = findViewById(R.id.drillTipsTextView);

        // Get data passed from MainActivity
        String drillName = getIntent().getStringExtra("drillName");

        // Set drill name
        if (drillName != null) {
            drillNameTextView.setText(drillName);
            // Populate dummy data based on drill name
            populateDrillData(drillName);
        } else {
            drillNameTextView.setText("No Drill Selected");
            drillDescriptionTextView.setText("Please go back and select a drill from the main screen.");
            drillTipsTextView.setText("");
        }
    }

    /**
     * Populates dummy data for drill image, description, and tips based on the drill name.
     * In a real application, this data would come from a database or API.
     * @param drillName The name of the selected drill.
     */
    private void populateDrillData(String drillName) {
        switch (drillName) {
            case "Drill 1 (Cordless)":
                drillImageView.setImageResource(R.drawable.placeholder_drill_image); // Use your placeholder image
                drillDescriptionTextView.setText("A versatile cordless drill perfect for everyday tasks. Features a powerful motor and long-lasting battery. Ideal for drilling into wood, plastic, and light metal.");
                drillTipsTextView.setText("1. Keep battery charged.\n2. Use appropriate torque settings.\n3. Store in a dry place.");
                break;
            case "Drill 2 (Hammer)":
                drillImageView.setImageResource(R.drawable.placeholder_drill_image); // Use your placeholder image
                drillDescriptionTextView.setText("A robust hammer drill designed for heavy-duty applications, including concrete and masonry. Provides a hammering action for faster drilling in tough materials.");
                drillTipsTextView.setText("1. Engage hammer function for masonry.\n2. Use carbide-tipped bits.\n3. Wear hearing protection.");
                break;
            case "Drill 3 (Impact)":
                drillImageView.setImageResource(R.drawable.placeholder_drill_image); // Use your placeholder image
                drillDescriptionTextView.setText("An impact drill delivers strong, rotational bursts of power, ideal for driving long screws and bolts. Compact and powerful for demanding fastening jobs.");
                drillTipsTextView.setText("1. Best for driving fasteners.\n2. Use impact-rated bits.\n3. Don't overtighten.");
                break;
            default:
                drillImageView.setImageResource(R.drawable.placeholder_drill_image);
                drillDescriptionTextView.setText("No specific details available for this drill.");
                drillTipsTextView.setText("");
                break;
        }
    }
}
