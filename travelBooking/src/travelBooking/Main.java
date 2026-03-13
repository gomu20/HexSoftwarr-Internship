package travelBooking;


	import java.util.Scanner;

	public class Main {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        String name;
	        int choice;
	        int price = 0;
	        String destination = "";

	        System.out.println("----- Travel Booking System -----");

	        System.out.print("Enter Passenger Name: ");
	        name = sc.nextLine();

	        System.out.println("Select Destination");
	        System.out.println("1. Chennai - Rs 500");
	        System.out.println("2. Bangalore - Rs 700");
	        System.out.println("3. Hyderabad - Rs 900");

	        System.out.print("Enter choice: ");
	        choice = sc.nextInt();

	        if (choice == 1) {
	            destination = "Chennai";
	            price = 500;
	        }
	        else if (choice == 2) {
	            destination = "Bangalore";
	            price = 700;
	        }
	        else if (choice == 3) {
	            destination = "Hyderabad";
	            price = 900;
	        }
	        else {
	            System.out.println("Invalid choice");
	            return;
	        }

	        System.out.println("\nBooking Successful!");
	        System.out.println("Passenger Name: " + name);
	        System.out.println("Destination: " + destination);
	        System.out.println("Ticket Price: Rs " + price);
	    }
	}


