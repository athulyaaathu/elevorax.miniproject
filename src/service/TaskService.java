package service;

import enums.Priority;
import enums.Status;

public interface TaskService {
     void addTask(int id, String title, Priority priority, Status status, String assignee);
     void updateTask(int id,String title,Priority priority,Status status,String assignee);
     void viewAllTasks();
     void deleteParticularTask(int id);
     void checkStatus(Status currentstatus,Status newstatus);
     void displayStatus(Status status,Status status1,Status status2);
     void filteringTasks(String assignee,Priority priority);
}
