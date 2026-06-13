package MiniProject.NumberGuessing;

public class app {
  public static void main(String[] args) {
    game g = new game();
    int number = g.getRandomNumber();
    String difficulty = g.gameplay();
    rules.gameRules(difficulty, number);
  }
}
