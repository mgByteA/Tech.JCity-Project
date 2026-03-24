package usermodule;
import java.util.Scanner;

public class User
{
    public int id;
    public String name, location;

    public void input(Scanner sc) 
    {
        System.out.print("Enter User ID: ");
        id = sc.nextInt(); sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Location: ");
        location = sc.nextLine();
    }

    public void display()
    {
        System.out.println("User ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
    }
}