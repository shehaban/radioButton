package com.shehab.radiobutton;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.shehab.radiobutton.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private RadioGroup colorRadioGroup;
    private RadioButton selectedRadioButton;
    private Button submitButton;


    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find the views from our XML layout using their IDs
        colorRadioGroup = findViewById(R.id.colorRadioGroup);
        submitButton = findViewById(R.id.submitButton);

        // Set a click listener on the button to perform an action when it's clicked
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Step 1: Find the ID of the selected RadioButton within the RadioGroup
                int selectedId = colorRadioGroup.getCheckedRadioButtonId();

                // Step 2: Check if any button is actually selected.
                // If no default is set and user doesn't click, this could be -1.
                if (selectedId == -1) {
                    Toast.makeText(MainActivity.this, "Please select a color!", Toast.LENGTH_SHORT).show();
                } else {
                    // Step 3: Find the selected RadioButton view using its ID
                    selectedRadioButton = findViewById(selectedId);

                    // Step 4: Get the text from the selected RadioButton
                    String selectedColor = selectedRadioButton.getText().toString();

                    // Step 5: Show the result to the user in a Toast message
                    Toast.makeText(MainActivity.this, "You chose: " + selectedColor, Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}