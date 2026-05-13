package MiniProject.TaskTracker;
import java.util.ArrayList;;

public class TaskManager {
  private ArrayList<Task> tasks = new ArrayList<>();

  public void addTask(String name){
    tasks.add(new Task(name));
  }

  public void markAsDone(int index){
    tasks.get(index-1).markDone();;
  }

  public void removeTask(){
    ArrayList<Task> toRemove = new ArrayList<>();
    for (Task t : tasks){
      if (t.getdone()) {
        toRemove.add(t);
      }
    }
    tasks.removeAll(toRemove);
  }

  public static void ShowDashboard(){
    System.out.println("===Task Track===");
    System.out.println("1. Show Task");
    System.out.println("2. Add Task");
    System.out.println("3. Mark as Done");
    System.out.println("4. Remove Done Task");
    System.out.println("5. Exit");
  }

  public void showTask(){
    if (tasks.isEmpty()){
      System.out.println("No Task Available Yet\n");
    } else {
      int count = 1;
      for (Task t : tasks){
        System.out.println(count + ". " + t);
        count++;
      }
    }
  }
}
