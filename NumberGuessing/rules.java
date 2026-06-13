package MiniProject.NumberGuessing;
import java.util.Scanner;
public class rules {
  public static void gameRules(String difficulty, int number){
    Scanner sc = new Scanner(System.in);
    int attemps = 0;
    String difficultyLevel;
    while (true) {
      System.out.print("Select difficulty (Easy, Medium, Hard): ");
      difficultyLevel = sc.nextLine();

      if (difficultyLevel.equalsIgnoreCase("hard")) {
          System.out.println("You choose hard level!");
          attemps = 3;
          break;
      } else if (difficultyLevel.equalsIgnoreCase("medium")) {
          System.out.println("You choose medium level!");
          attemps = 5;
          break;
      } else if (difficultyLevel.equalsIgnoreCase("easy")) {
          System.out.println("You choose easy level!");
          attemps = 10;
          break;
      } else {
          System.out.println("Invalid input, please try again!");
      }
    }

    while (attemps > 0) {
      System.out.println("you have " + attemps + " attemps!");
      int guess = sc.nextInt();

      if (guess == number) {
        System.out.println("You Won! the number was " + number);
        break;
      } else if (guess > number) {
        System.out.println("You wrong! " + guess + " is to high");
        attemps--;
      } else if (guess < number) {
        System.out.println("You wrong! " + guess + " is to low");
        attemps--;
      }
      
      if (attemps == 0) {
        System.out.println("Your attemps is " + attemps + " you lose!");
        break;
      }
    }
  }
}
