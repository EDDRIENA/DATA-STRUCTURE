/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ToDoList;

/**
 *
 * @author HP
 */
public class TaskList {
    
    
    private static class Node {
        Task data;
        Node next;

        Node(Task data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public TaskList() {
        head = null;
        size = 0;
    }

    public boolean isEmpty() { return head == null; }
    public int getSize()     { return size; }

   
    public Task findTask(String name) {
        Node current = head;
        while (current != null) {
            if (current.data.getTaskName().equalsIgnoreCase(name)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

   
    public boolean addTask(Task newTask) {
        if (findTask(newTask.getTaskName()) != null) {
            return false;
        }
        Node newNode = new Node(newTask);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
        return true;
    }

    
    public Task[] searchTasks(String keyword) {
        String key = keyword.toLowerCase();
        int count = 0;
        Node current = head;
        while (current != null) {
            if (current.data.getTaskName().toLowerCase().contains(key)) {
                count++;
            }
            current = current.next;
        }
        Task[] result = new Task[count];
        int i = 0;
        current = head;
        while (current != null) {
            if (current.data.getTaskName().toLowerCase().contains(key)) {
                result[i++] = current.data;
            }
            current = current.next;
        }
        return result;
    }

    
    public Task[] toArray() {
        Task[] result = new Task[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            result[i++] = current.data;
            current = current.next;
        }
        return result;
    }
}
    

