package com.example.arplacementapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.TextView;
import android.widget.Toast;

import com.google.ar.core.Anchor;
import com.google.ar.core.HitResult;
import com.google.ar.core.Plane;
import com.google.ar.sceneform.AnchorNode;
import com.google.ar.sceneform.rendering.Color;
import com.google.ar.sceneform.rendering.MaterialFactory;
import com.google.ar.sceneform.rendering.ModelRenderable;
import com.google.ar.sceneform.ux.ArFragment;
import com.google.ar.sceneform.ux.TransformableNode;
import com.google.ar.sceneform.math.Vector3; // Explicitly import Vector3
import com.google.ar.sceneform.rendering.ShapeFactory; // Explicitly import ShapeFactory

import java.util.Objects;

public class ArViewActivity extends AppCompatActivity {

    private ArFragment arFragment;
    private ModelRenderable drillObjectRenderable;
    private TextView instructionsTextView;
    private AnchorNode placedAnchorNode = null; // To keep track of the placed object for single placement

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ar_view);

        instructionsTextView = findViewById(R.id.instructionsTextView);
        arFragment = (ArFragment) getSupportFragmentManager().findFragmentById(R.id.arFragment);

        // Build the 3D model (a simple colored cube or cone)
        // We'll create a cube here. You can change the shape and color.
        MaterialFactory.makeOpaqueWithColor(this, new Color(android.graphics.Color.BLUE))
                .thenAccept(material -> {
                    drillObjectRenderable = ModelRenderable.builder()
                            .setSource(this, ShapeFactory.makeCube( // Use ShapeFactory directly
                                    new Vector3(0.1f, 0.1f, 0.1f), // Size of the cube (10cm)
                                    new Vector3(0.0f, 0.0f, 0.0f), // Center of the cube
                                    material))
                            .setRegistryId("drillObject")
                            .build();
                })
                .exceptionally(throwable -> {
                    Toast.makeText(this, "Unable to load drill object: " + throwable.getMessage(), Toast.LENGTH_LONG).show();
                    return null;
                });


        // Set up the tap listener for the AR fragment
        arFragment.setOnTapArPlaneListener(
                (HitResult hitResult, Plane plane, MotionEvent motionEvent) -> {
                    // Check if the renderable is ready
                    if (drillObjectRenderable == null) {
                        Toast.makeText(this, "Drill object not loaded yet. Please wait.", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Optional: Only allow one object at a time
                    // If an object is already placed, remove it before placing a new one
                    if (placedAnchorNode != null) {
                        placedAnchorNode.setParent(null); // Detach from the scene
                        placedAnchorNode = null; // Clear the reference
                    }

                    // Create an anchor at the hit result location
                    Anchor anchor = hitResult.createAnchor();
                    AnchorNode anchorNode = new AnchorNode(anchor);
                    anchorNode.setParent(arFragment.getArSceneView().getScene());

                    // Create a TransformableNode to allow scaling and rotation
                    TransformableNode drillNode = new TransformableNode(arFragment.getTransformationSystem());
                    drillNode.setParent(anchorNode);
                    drillNode.setRenderable(drillObjectRenderable);
                    drillNode.select(); // Select the node to show the transformation handles

                    placedAnchorNode = anchorNode; // Store the reference to the placed object
                    instructionsTextView.setText("Drill marker placed! You can move/scale it.");
                });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Check ARCore availability and prompt user if needed
        // This is typically handled by ArFragment itself, but good to be aware.
    }

    @Override
    protected void onPause() {
        super.onPause();
    }
}
