import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int generatedNumber = new Random().nextInt(100);
        int attemps = 0;
        int numberEntered = 0;

        while (attemps < 5) {
            System.out.println("Enter a number between 0 and 100: ");
            numberEntered = sc.nextInt();
            attemps++;

            if (numberEntered == generatedNumber) {
                System.out.println("Congratulations! You guessed the number correctly on your " + attemps + " try.");
                break;
            } else if (numberEntered < generatedNumber) {
                System.out.println("The number entered is less than the number generated.");
            } else {
                System.out.println("The number entered is greater than the number generated.");
            }

        }
        if (attemps == 5 && numberEntered != generatedNumber) {
            System.out.println("You were unable to guess the number in 5 attempts. The number was: " + generatedNumber);
        }
    }
}
