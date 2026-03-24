package jobmodule;
import java.util.Scanner;

public class Job 
{
    public String title, company, location;

    public void input(Scanner sc) {
        System.out.print("Enter Job Title: ");
        title = sc.nextLine();

        System.out.print("Enter Company: ");
        company = sc.nextLine();

        System.out.print("Enter Location: ");
        location = sc.nextLine();
    }

    public void display() {
        System.out.println("Job: " + title);
        System.out.println("Company: " + company);
        System.out.println("Location: " + location);
    }
}