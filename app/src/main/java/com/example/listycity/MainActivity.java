package com.example.listycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import android.widget.Button;
import android.view.View;



public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> cities;

    Button addButton, deleteButton, confirmButton;
    EditText cityInput;

    LinearLayout inputContainer;


    int selectedPosition = -1; // Tracks selected city

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect UI elements
        cityList = findViewById(R.id.city_list);
        addButton = findViewById(R.id.add_city_btn);
        deleteButton = findViewById(R.id.delete_city_btn);
        confirmButton = findViewById(R.id.confirm_btn);
        cityInput = findViewById(R.id.city_input);
        inputContainer = findViewById(R.id.input_container);

        // Initialize city list
        cities = new ArrayList<>(Arrays.asList("Edmonton", "Montréal", "Vancouver"));

        // ArrayAdapter for ListView
        cityAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_single_choice, cities);
        cityList.setAdapter(cityAdapter);
        cityList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        // Handle selection
        cityList.setOnItemClickListener((parent, view, position, id) -> selectedPosition = position);

        // ADD CITY button → just clear input
        addButton.setOnClickListener(v -> {
            inputContainer.setVisibility(View.VISIBLE);
            cityInput.setText("");
        });

        // CONFIRM → add new city
        confirmButton.setOnClickListener(v -> {
            String newCity = cityInput.getText().toString().trim();
            if(!newCity.isEmpty()){
                cities.add(newCity);
                cityAdapter.notifyDataSetChanged();
                cityInput.setText("");
            }
        });

        // DELETE CITY → remove selected city
        deleteButton.setOnClickListener(v -> {
            if(selectedPosition != -1){
                cities.remove(selectedPosition);
                cityAdapter.notifyDataSetChanged();
                cityList.clearChoices();
                selectedPosition = -1;
            }
        });
    }
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
}