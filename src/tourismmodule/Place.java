package tourismmodule;
import java.util.Scanner;

public class Place
{
    public String name, location;

    public void input(Scanner sc)
    {
        System.out.print("Enter Place Name: ");
        name = sc.nextLine();

        System.out.print("Enter Location: ");
        location = sc.nextLine();
    }

    public void display() 
    {
        System.out.println("Place: " + name);
        System.out.println("Location: " + location);
    }
}