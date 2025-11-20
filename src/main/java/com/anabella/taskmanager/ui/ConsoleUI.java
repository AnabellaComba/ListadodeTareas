package com.anabella.taskmanager.ui;

import java.time.LocalDate;
import java.util.Scanner;

import com.anabella.taskmanager.model.Task;
import com.anabella.taskmanager.storage.FileStorage;
import com.anabella.taskmanager.storage.TaskService;

public class ConsoleUI {

    private final TaskService service;
    private final Scanner sc = new Scanner(System.in);

    public ConsoleUI(TaskService service) {
        this.service = service;
    }

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n--- TASK MANAGER ---");
            System.out.println("1. Crear tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Marcar tarea como completada");
            System.out.println("4. Editar tarea");
            System.out.println("5. Borrar tarea");
            System.out.println("0. Salir");
            System.out.print("Elige opción: ");

            String op = sc.nextLine().trim();

            switch (op) {
                case "1" -> createTask();
                case "2" -> listTasks();
                case "3" -> markDone();
                case "4" -> editTask();
                case "5" -> deleteTask();
                case "0" -> running = false;
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void createTask() {
        System.out.print("Título: ");
        String title = sc.nextLine();

        System.out.print("Descripción (opcional): ");
        String desc = sc.nextLine();

        System.out.print("Fecha límite YYYY-MM-DD (opcional): ");
        String d = sc.nextLine();
        LocalDate due = d.isBlank() ? null : LocalDate.parse(d);

        Task t = service.addTask(title, desc, due);
        System.out.println("Tarea creada con ID: " + t.getId());
    }

    private void listTasks() {
        var all = service.listAll();
        if (all.isEmpty()) {
            System.out.println("No hay tareas.");
            return;
        }
        all.forEach(System.out::println);
    }

    private void markDone() {
        System.out.print("ID de tarea: ");
        String id = sc.nextLine();
        if (service.markDone(id)) System.out.println("Tarea marcada como DONE.");
        else System.out.println("No se encontró la tarea.");
    }

    private void editTask() {
        System.out.print("ID de tarea a editar: ");
        String id = sc.nextLine();

        System.out.print("Nuevo título (enter para dejar igual): ");
        String title = sc.nextLine();

        System.out.print("Nueva descripción (enter para dejar igual): ");
        String desc = sc.nextLine();

        System.out.print("Nueva fecha (YYYY-MM-DD) (enter para dejar igual): ");
        String d = sc.nextLine();
        LocalDate due = d.isBlank() ? null : LocalDate.parse(d);

        if (service.update(id, title, desc, due))
            System.out.println("Tarea actualizada.");
        else
            System.out.println("No encontrada.");
    }

    private void deleteTask() {
        System.out.print("ID de tarea: ");
        String id = sc.nextLine();
        if (service.delete(id))
            System.out.println("Tarea eliminada.");
        else
            System.out.println("No encontrada.");
    }

    public static void main(String[] args) {
        FileStorage storage = new FileStorage("tasks.json");
        TaskService service = new TaskService(storage);
        new ConsoleUI(service).start();
    }
}
