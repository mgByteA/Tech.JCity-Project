package emergencymodule;
import java.util.Scanner;

public class Emergency 
{
    public String service, location;
    public int number;

    public void input(Scanner sc) 
    {
        System.out.print("Enter Service: ");
        service = sc.nextLine();

        System.out.print("Enter Contact Number: ");
        number = sc.nextInt(); sc.nextLine();

        System.out.print("Enter Location: ");
        location = sc.nextLine();
    }

    public void display() 
    {
        System.out.println("Service: " + service);
        System.out.println("Number: " + number);
        System.out.println("Location: " + location);
    }
}