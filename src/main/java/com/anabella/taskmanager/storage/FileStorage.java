package com.anabella.taskmanager.storage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.List;

import com.anabella.taskmanager.model.Task;
import com.anabella.taskmanager.service.LocalDateAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class FileStorage {

    private final Path file;
    private final Gson gson;

    public FileStorage(String filename) {
        this.file = Paths.get(filename);
        GsonBuilder gb = new GsonBuilder();
        gb.registerTypeAdapter(LocalDate.class, new LocalDateAdapter());
        this.gson = gb.setPrettyPrinting().create();
    }

    public List<Task> load() throws IOException {
        if (!Files.exists(file)) return new java.util.ArrayList<>();
        String json = Files.readString(file);
        Type listType = new TypeToken<List<Task>>(){}.getType();
        return gson.fromJson(json, listType);
    }

    public void save(List<Task> tasks) throws IOException {
        String json = gson.toJson(tasks);
        Files.write(file, json.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}
