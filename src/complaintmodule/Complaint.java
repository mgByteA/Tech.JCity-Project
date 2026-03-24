package complaintmodule;
import java.util.Scanner;

public class Complaint
{
    public int id;
    public String issue, location;

    public void input(Scanner sc) 
    {
        System.out.print("Enter Complaint ID: ");
        id = sc.nextInt(); sc.nextLine();

        System.out.print("Enter Issue: ");
        issue = sc.nextLine();

        System.out.print("Enter Location: ");
        location = sc.nextLine();
    }

    public void display() 
    {
        System.out.println("Complaint ID: " + id);
        System.out.println("Issue: " + issue);
        System.out.println("Location: " + location);
    }
}