package MiniProject.TaskTracker;
import java.util.*;

public class App {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    TaskManager myTasks = new TaskManager();

    boolean end = true;
    while (end) {
      TaskManager.ShowDashboard();
      System.out.print("choose : ");
      int userOption = in.nextInt();
      in.nextLine();

      switch (userOption) {
        case 1:
          myTasks.showTask();
          break;
        case 2:
          System.out.print("Insert Task : ");
          String taskName = in.nextLine();
          myTasks.addTask(taskName);
          System.out.println("Adding Task...\n");
          break;
        case 3:
          System.out.print("Mark task you have finished : ");
          int finishedTask = in.nextInt();
          in.nextLine();
          myTasks.markAsDone(finishedTask);
          System.out.println("Marking Task...\n");
          break;
        case 4:
          myTasks.removeTask();
          System.out.println("Removing Task...\n");
          break;
        case 5:
          end = false;
          break;
        default:
          break;
      }
    }

  }
}
