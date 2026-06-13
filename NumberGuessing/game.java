package MiniProject.NumberGuessing;
import java.util.Scanner;
import java.util.Random;
public class game {
  public String gameplay(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Welcome to Number Random Challege!");
    System.out.print("Select the difficulty (Easy, Medium, Hard) : ");
    String difficulty = sc.nextLine();
    return difficulty;
  }

  public int getRandomNumber(){
    Random rand = new Random();
    return rand.nextInt(100);
  }
}
