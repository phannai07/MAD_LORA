package com.example.lab_mvc.model;


import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    private static TaskRepository instance;
    private final List<Task> taskList = new ArrayList<>();

    //  Singleton pattern — only one instance of repository
    public static TaskRepository getInstance() {
        if (instance == null) {
            instance = new TaskRepository();
        }
        return instance;
    }

    //  Add new task
    public void addTask(Task task) {
        taskList.add(task);
    }

    //  Get all tasks
    public List<Task> getAllTasks() {
        return taskList;
    }
}
