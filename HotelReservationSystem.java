//Codealpha java internship task3
import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String customerName = "";
        String mobileNumber = "";
        String roomType = "";
        int roomNumber = 0;
        int price = 0;

        boolean booked = false;

        while (true) {

            System.out.println("\n========== HOTEL RESERVATION SYSTEM ==========");
            System.out.println("1. Book Room");
            System.out.println("2. View Booking");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    if (booked) {
                        System.out.println("A room is already booked!");
                        break;
                    }

                    System.out.print("Enter Customer Name: ");
                    customerName = sc.nextLine();

                    System.out.print("Enter Mobile Number: ");
                    mobileNumber = sc.nextLine();

                    System.out.println("\nSelect Room Type");
                    System.out.println("1. Standard (₹1000)");
                    System.out.println("2. Deluxe (₹2000)");
                    System.out.println("3. Suite (₹3000)");

                    System.out.print("Enter Option: ");
                    int option = sc.nextInt();

                    if (option == 1) {
                        roomType = "Standard";
                        price = 1000;
                    } else if (option == 2) {
                        roomType = "Deluxe";
                        price = 2000;
                    } else if (option == 3) {
                        roomType = "Suite";
                        price = 3000;
                    } else {
                        System.out.println("Invalid Room Type!");
                        break;
                    }

                    System.out.print("Enter Room Number (101-105): ");
                    roomNumber = sc.nextInt();

                    booked = true;

                    System.out.println("\nRoom Booked Successfully!");
                    System.out.println("Total Amount: ₹" + price);

                    break;

                case 2:

                    if (!booked) {
                        System.out.println("No Booking Found!");
                    } else {

                        System.out.println("\n========== BOOKING DETAILS ==========");
                        System.out.println("Customer Name : " + customerName);
                        System.out.println("Mobile Number : " + mobileNumber);
                        System.out.println("Room Number   : " + roomNumber);
                        System.out.println("Room Type     : " + roomType);
                        System.out.println("Price         : ₹" + price);
                    }

                    break;

                case 3:

                    if (!booked) {
                        System.out.println("No Booking Available.");
                    } else {

                        booked = false;

                        customerName = "";
                        mobileNumber = "";
                        roomType = "";
                        roomNumber = 0;
                        price = 0;

                        System.out.println("Booking Cancelled Successfully!");
                    }

                    break;

                case 4:

                    System.out.println("Thank You For Visiting!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}