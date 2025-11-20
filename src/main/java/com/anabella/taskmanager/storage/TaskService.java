package com.anabella.taskmanager.storage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.anabella.taskmanager.model.Task;

public class TaskService {

    private final List<Task> tasks;
    private final FileStorage storage;

    public TaskService(FileStorage storage) {
        this.storage = storage;
        List<Task> loaded;
        try { loaded = storage.load(); }
        catch (IOException e) { loaded = new ArrayList<>(); }
        this.tasks = new ArrayList<>(loaded);
    }

    public Task addTask(String title, String desc, LocalDate dueDate) {
        Task t = new Task(title, desc, dueDate);
        tasks.add(t);
        persist();
        return t;
    }

    public List<Task> listAll() {
        return new ArrayList<>(tasks);
    }

    public Optional<Task> findById(String id) {
        return tasks.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public boolean delete(String id) {
        boolean removed = tasks.removeIf(t -> t.getId().equals(id));
        if (removed) persist();
        return removed;
    }

    public boolean markDone(String id) {
        return findById(id).map(t -> {
            t.setStatus(Task.Status.DONE);
            persist();
            return true;
        }).orElse(false);
    }

    public boolean update(String id, String title, String desc, LocalDate due) {
        Optional<Task> ot = findById(id);
        if (ot.isPresent()) {
            Task t = ot.get();
            if (title != null && !title.isBlank()) t.setTitle(title);
            t.setDescription(desc);
            t.setDueDate(due);
            persist();
            return true;
        }
        return false;
    }

    private void persist() {
        try { storage.save(tasks); }
        catch (IOException e) { System.err.println("ERROR guardando tareas: " + e.getMessage()); }
    }
}
