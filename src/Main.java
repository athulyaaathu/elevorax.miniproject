import enums.Priority;
import enums.Status;
import service.Impl.TaskServiceImpl;

public class Main {
    public static void main(String[] args) {
        TaskServiceImpl object=new TaskServiceImpl();
        object.addTask(1,"create login page", Priority.HIGH, Status.TODO,"anu");
        object.addTask(2,"add bank details",Priority.LOW,Status.IN_PROGRESS,"nivin");
        object.addTask(3,"cordinating",Priority.LOW,Status.DONE,"athul");
        object.addTask(4,"create payment page",Priority.MEDIUM,Status.IN_PROGRESS,"rahul");
        object.addTask(5,"create transaction history",Priority.HIGH,Status.DONE,"praveen");
        object.updateTask(1,"create login page",Priority.HIGH,Status.TODO,"rahul");
        object.viewAllTasks();
        object.deleteParticularTask(3);
        object.updateTask(2,"add bank details",Priority.LOW,Status.DONE,"nivin");
        object.displayStatus(Status.TODO,Status.IN_PROGRESS,Status.DONE);
        object.filteringTasks("rahul",Priority.HIGH);
        object.addTask(6," ",Priority.HIGH,Status.DONE,"mia");
    }
}