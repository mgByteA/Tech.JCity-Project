package reviewmodule;
import java.util.Scanner;

public class Review 
{
    String feedback;

    public void input(Scanner sc) {
        System.out.print("Enter Feedback: ");
        feedback = sc.nextLine();
    }

    public void display() {
        System.out.println("Feedback: " + feedback);
    }
}