package mainmodule;

import java.util.Scanner;
import java.awt.Desktop;
import java.net.URI;

import usermodule.User;
import complaintmodule.Complaint;
import tourismmodule.Place;
import jobmodule.Job;
import businessmodule.Business;
import emergencymodule.Emergency;
import adminmodule.Admin;
import reviewmodule.Review;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        User u = new User();
        Complaint c = new Complaint();
        Place p = new Place();
        Job j = new Job();
        Business b = new Business();
        Emergency e = new Emergency();
        Admin a = new Admin();
        Review r = new Review();

        do {
            System.out.println("\n===== SmartCity Menu =====");
            System.out.println("1. User");
            System.out.println("2. Complaint");
            System.out.println("3. Place");
            System.out.println("4. Job");
            System.out.println("5. Business");
            System.out.println("6. Emergency");
            System.out.println("7. Admin");
            System.out.println("8. Review");
            System.out.println("9. Show All");
            System.out.println("10. Search by Location");
            System.out.println("11. Open Location in Map");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: u.input(sc); break;
                case 2: c.input(sc); break;
                case 3: p.input(sc); break;
                case 4: j.input(sc); break;
                case 5: b.input(sc); break;
                case 6: e.input(sc); break;
                case 7: a.input(sc); break;
                case 8: r.input(sc); break;

                case 9:
                    u.display();
                    c.display();
                    p.display();
                    j.display();
                    b.display();
                    e.display();
                    a.display();
                    r.display();
                    break;

                case 10:
                    System.out.print("Enter location: ");
                    String loc = sc.nextLine();

                    boolean found = false;

                    if (j.location != null && j.location.equalsIgnoreCase(loc)) {
                        System.out.println("\nJob Found:");
                        System.out.println(j.company + " provides " + j.title + " job in " + loc);
                        found = true;
                    }

                    if (b.location != null && b.location.equalsIgnoreCase(loc)) {
                        System.out.println("\nBusiness Found:");
                        System.out.println(b.name + " (" + b.type + ") available in " + loc);
                        found = true;
                    }

                    if (p.location != null && p.location.equalsIgnoreCase(loc)) {
                        System.out.println("\nPlace Found:");
                        System.out.println(p.name + " is located in " + loc);
                        found = true;
                    }

                    if (e.location != null && e.location.equalsIgnoreCase(loc)) {
                        System.out.println("\nEmergency Service:");
                        System.out.println(e.service + " available in " + loc + " (Contact: " + e.number + ")");
                        found = true;
                    }

                    if (!found) {
                        System.out.println("No data found for this location");
                    }

                    break;

                case 11:
                    System.out.print("Enter company: ");
                    String comp = sc.nextLine();

                    System.out.print("Enter location: ");
                    String locMap = sc.nextLine();

                    try {
                        String url = "https://www.google.com/maps/search/" + comp + "+" + locMap;
                        Desktop.getDesktop().browse(new URI(url));
                    } catch (Exception ex) {
                        System.out.println("Error opening map");
                    }
                    break;                case 0:
                    System.out.println("Exit...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }
}