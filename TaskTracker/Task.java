package MiniProject.TaskTracker;

public class Task {
  private String name;
  private boolean done;

  public Task(String name){
    this.name = name;
    this.done = false;
  }

  public void markDone(){
    done = true;
  }

  public boolean getdone() {
    return done;
  }

  public String toString(){
    return name + " | Status : " + (done ? "Done" : "Not Yet");
  }
}
