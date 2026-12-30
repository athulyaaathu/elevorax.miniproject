package service.Impl;

import enums.Priority;
import enums.Status;
import exception.InvalidStatusTransitionException;
import model.Task;
import repository.TaskRepo;
import service.TaskService;

public class TaskServiceImpl implements TaskService {
    TaskRepo taskrepo = new TaskRepo();

    @Override
    public void addTask(int id, String title, Priority priority, Status status, String assignee){

            if (id <= 0) {
                throw new IllegalArgumentException("Task ID must be greater than zero");
            }

            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException("Task title cannot be empty");
            }
            if (priority == null) {
                throw new IllegalArgumentException("Priority cannot be null");
            }
            if (status == null) {
                throw new IllegalArgumentException("Status cannot be null");
            }
            if (assignee == null || assignee.isBlank()) {
                throw new IllegalArgumentException("Assignee cannot be empty");
            }

            Task obj = new Task(id, title, priority, status, assignee);
            taskrepo.addTask(obj);
        }

    @Override
    public void updateTask(int id, String title, Priority priority, Status status, String assignee) {
        Task update = new Task(id, title, priority, status, assignee);
        Task task = taskrepo.findAllTask(id);
        checkStatus(task.getStatus(), status);
        task.setStatus(status);
        taskrepo.updateTask(id, update);
    }

    @Override
    public void viewAllTasks() {
        taskrepo.viewAllTasks();
    }

    @Override
    public void deleteParticularTask(int id) {
        taskrepo.deleteParticulartask(id);
    }

    @Override
    public void checkStatus(Status currentstatus, Status newstatus) {
        if (currentstatus == Status.TODO && newstatus == Status.IN_PROGRESS) {
            System.out.println("valid transaction");
        } else if (currentstatus == Status.IN_PROGRESS && newstatus == Status.DONE) {
            System.out.println("valid transaction");
        }
        else if (currentstatus == newstatus) {
            System.out.println("valid status");
        }
         else {
            throw new InvalidStatusTransitionException("invalid status transaction");
        }
    }

    @Override
    public void displayStatus(Status status,Status status1,Status status2) {
        System.out.println("TODO : ");
        for (Task statusTask : taskrepo.getAllTasks()) {
            if (statusTask.getStatus() == status) {
                System.out.println(statusTask.getId() + " - " + statusTask.gettitle());
            }
        }
        System.out.println("IN PROGRESS :");
            for (Task statusTask : taskrepo.getAllTasks()) {
                if (statusTask.getStatus() == status1) {
                    System.out.println(statusTask.getId() + " - " + statusTask.gettitle());
                }
            }
        System.out.println("DONE :");
        for (Task statusTask : taskrepo.getAllTasks()) {
            if (statusTask.getStatus() == status2){
                System.out.println(statusTask.getId() + " - " + statusTask.gettitle());
            }
        }
        }

    @Override
    public void filteringTasks(String assignee,Priority priority) {
        System.out.println(assignee);
        for (Task name:taskrepo.getAllTasks()){
            if (name.getAssignee().equals(assignee)){
                System.out.println(name.getId() + " - " + name.gettitle());
            }
        }
        System.out.println(priority);
        for (Task values:taskrepo.getAllTasks()){
            if (values.getPriority() == priority){
                System.out.println(values.getId() + " - " + values.gettitle());
            }
        }
    }
}