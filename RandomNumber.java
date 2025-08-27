import java.util.Scanner;
import java.util.Random;

public class RandomNumber {
  public static void main(String[] args) {

    // RANDOM NUMBER
    Scanner scanner = new Scanner(System.in);
    int attempt = 0;


    while(true){
      System.out.print("Pick the right number from 1 to 10 : ");

      int correctNumber = 3;
      int userInput = scanner.nextInt();

      if(userInput != correctNumber){
        attempt++;
        System.out.println("Try again");
      }
      else{
        System.out.println("The correct number is " + correctNumber);
        break;
      }
    }
    System.out.println("You attempted " + attempt + " number of times");
  }
}
