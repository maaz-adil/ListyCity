package com.example.listycity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.Toast;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private Button btnAdd, btnDelete;
    private ArrayList<String> cities;
    private ArrayAdapter<String> adapter;
    private int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        btnAdd = findViewById(R.id.btnAdd);
        btnDelete = findViewById(R.id.btnDelete);

        cities = new ArrayList<>();
        cities.add("Karachi");
        cities.add("Lahore");

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                cities
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
        });

        btnAdd.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Add City");

            final EditText input = new EditText(MainActivity.this);
            input.setHint("Enter city name");
            builder.setView(input);

            builder.setPositiveButton("Add", (dialog, which) -> {
                String city = input.getText().toString().trim();
                if (!city.isEmpty()) {
                    cities.add(city);
                    adapter.notifyDataSetChanged();
                }
            });

            builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

            builder.show();
        });


        btnDelete.setOnClickListener(v -> {
            if (selectedIndex != -1) {
                cities.remove(selectedIndex);
                selectedIndex = -1;
                adapter.notifyDataSetChanged();
            } else {
                Toast.makeText(this, "Please select a city to delete", Toast.LENGTH_SHORT).show();
            }
        });

    }
}
