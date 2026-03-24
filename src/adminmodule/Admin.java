package adminmodule;
import java.util.Scanner;

public class Admin 
{
    public String name;

    public void input(Scanner sc) 
    {
        System.out.print("Enter Admin Name: ");
        name = sc.nextLine();
    }

    public void display()
    {
        System.out.println("Admin: " + name);
    }
}