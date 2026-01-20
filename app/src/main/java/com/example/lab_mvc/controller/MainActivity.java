package com.example.lab_mvc.controller;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.lab_mvc.R;
import com.example.lab_mvc.adapter.TaskAdapter;
import com.example.lab_mvc.model.Task;
import com.example.lab_mvc.model.TaskRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TaskAdapter adapter;
    private FloatingActionButton fabAdd;
    private TaskRepository taskRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewTasks);
        fabAdd = findViewById(R.id.fabAdd);

        //  Use repository instead of local ArrayList
        taskRepository = TaskRepository.getInstance();
        adapter = new TaskAdapter(new ArrayList<>(taskRepository.getAllTasks()));
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddProjectActivity.class);
            startActivityForResult(intent, 1);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            String title = data.getStringExtra("title");
            String description = data.getStringExtra("description");

            // Add time and status for the 3rd and 4th arguments
            String time = "09:00 AM";
            String status = "To-do";

            Task newTask = new Task(title, description, time, status);
            taskRepository.addTask(newTask);

            adapter = new TaskAdapter(new ArrayList<>(taskRepository.getAllTasks()));
            recyclerView.setAdapter(adapter);
        }
    }

}
