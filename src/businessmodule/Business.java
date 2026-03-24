package businessmodule;
import java.util.Scanner;

public class Business 
{
    public String name, type, location;

    public void input(Scanner sc) 
    {
        System.out.print("Enter Business Name: ");
        name = sc.nextLine();

        System.out.print("Enter Type: ");
        type = sc.nextLine();

        System.out.print("Enter Location: ");
        location = sc.nextLine();
    }

    public void display()
    {
        System.out.println("Business: " + name);
        System.out.println("Type: " + type);
        System.out.println("Location: " + location);
    }
}