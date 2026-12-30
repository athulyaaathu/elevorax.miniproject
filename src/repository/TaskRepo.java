package repository;

import enums.Status;
import model.Task;

import java.util.ArrayList;

public class TaskRepo {
    ArrayList<Task> tasks = new ArrayList<>();
    public ArrayList<Task> getAllTasks(){
        return tasks;
    }

    public void addTask(Task newtask) {
        tasks.add(newtask);
        System.out.println("Task added successfully");
        System.out.println("updated task list : " + tasks);
    }
    public Task findAllTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }
    public void updateTask(int id,Task update) {
        Task existingtask = findAllTask(id);
        if (existingtask != null) {
            existingtask.title = update.title;
            existingtask.priority = update.priority;
            existingtask.status = update.status;
            existingtask.assignee = update.assignee;
            System.out.println("task updated successfully : " + tasks);
        } else {
            System.out.println("task not found");
        }
    }
    public void viewAllTasks(){
        System.out.println("view all tasks : " + tasks);
    }
    public void deleteParticulartask(int id){
        Task deletes=findAllTask(id);
        tasks.remove(deletes);
            System.out.println("deleted task successfully : " + tasks);
        }
        }


