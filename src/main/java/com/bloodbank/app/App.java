package com.bloodbank.app;

import java.util.ArrayList;
import java.util.Scanner;

class Donor {
    String name;
    String bloodGroup;
    String phone;

    Donor(String name, String bloodGroup, String phone) {
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
    }
}

public class App {
    static ArrayList<Donor> donors = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Blood Donation Management System ---");
            System.out.println("1. Add Donor");
            System.out.println("2. View All Donors");
            System.out.println("3. Search by Blood Group");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Blood Group: ");
                    String bg = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    donors.add(new Donor(name, bg, phone));
                    System.out.println("Donor added successfully!");
                    break;

                case 2:
                    for (Donor d : donors) {
                        System.out.println(d.name + " | " + d.bloodGroup + " | " + d.phone);
                    }
                    break;

                case 3:
                    System.out.print("Enter Blood Group to search: ");
                    String searchBG = sc.nextLine();
                    for (Donor d : donors) {
                        if (d.bloodGroup.equalsIgnoreCase(searchBG)) {
                            System.out.println(d.name + " | " + d.phone);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
