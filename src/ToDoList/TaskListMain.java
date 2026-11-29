/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ToDoList;

/**
 *
 * @author HP
 */
public class TaskListMain {
    
    public static void main(String[] args) {
        TaskList list = new TaskList();

        System.out.println("=== VIEW ALL (kosong) ===");
        printTasks(list.toArray());

        System.out.println("\n=== ADD ===");
        System.out.println(list.addTask(new Task("Finish report", "Submit to lecturer", "Pending"))
                ? "Task added successfully" : "Task already exists");
        System.out.println(list.addTask(new Task("Study DSA", "Chapter 3", "In Progress"))
                ? "Task added successfully" : "Task already exists");
        System.out.println(list.addTask(new Task("Finish report", "Duplicate test", "Pending"))
                ? "Task added successfully" : "Task already exists");

        System.out.println("\n=== VIEW ALL ===");
        printTasks(list.toArray());

        System.out.println("\n=== SEARCH 'study' ===");
        printTasks(list.searchTasks("study"));

        System.out.println("\n=== SEARCH 'xyz' ===");
        Task[] none = list.searchTasks("xyz");
        if (none.length == 0) {
            System.out.println("Task not found");
        }
    }

    private static void printTasks(Task[] tasks) {
        if (tasks.length == 0) {
            System.out.println("No task available");
            return;
        }
        for (int i = 0; i < tasks.length; i++) {
            System.out.println((i + 1) + ". " + tasks[i].getTaskName()
                    + " | " + tasks[i].getRemark()
                    + " | " + tasks[i].getStatus());
        }
    }
}
    

