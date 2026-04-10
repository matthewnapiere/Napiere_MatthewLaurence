package Napiere_Hotelroomreserve;
import java.util.Scanner;

public class Napiere_Hotelroomreserve {	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

	   // 7 floors, 5 rooms each
	    int hotel[][] = new int[7][5];

	     int choice;

	      do {
	         System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
	         System.out.println("1. View Rooms");
	         System.out.println("2. Check In");
	         System.out.println("3. Check Out");
	         System.out.println("4. Exit");
	         System.out.print("Enter choice: ");
	            choice = scanner.nextInt();

	            switch (choice) {
	                case 1:
	                    viewRooms(hotel);
	                    break;

	                case 2:
	                    checkIn(hotel, scanner);
	                    break;

	                case 3:
	                    checkOut(hotel, scanner);
	                    break;

	                case 4:
	                    System.out.println("Exiting program...");
	                    break;

	                default:
	                    System.out.println("Invalid choice!");
	            }

	        } while (choice != 4);

	        scanner.close();
	    }

	    // Display all rooms
	    public static void viewRooms(int[][] hotel) {
	        System.out.println("\nROOM STATUS:");

	        for (int i = hotel.length - 1; i >= 0; i--) {
	            System.out.print("Floor " + (i + 1) + ": ");
	            for (int j = 0; j < hotel[i].length; j++) {
	                System.out.print("[" + hotel[i][j] + "]");
	            }
	            System.out.println();
	        }
	    }

	    // Check-in logic
	    public static void checkIn(int[][] hotel, Scanner scanner) {
	        System.out.print("Enter floor (1-7): ");
	        int floor = scanner.nextInt();

	        System.out.print("Enter room (1-5): ");
	        int room = scanner.nextInt();

	        if (isValid(floor, room)) {
	            if (hotel[floor - 1][room - 1] == 0) {
	                hotel[floor - 1][room - 1] = 1;
	                System.out.println("Check-in successful!");
	            } else {
	                System.out.println("Room already occupied!");
	            }
	        } else {
	            System.out.println("Invalid floor or room number!");
	        }
	    }

	    // Check-out logic
	    public static void checkOut(int[][] hotel, Scanner scanner) {
	        System.out.print("Enter floor (1-7): ");
	        int floor = scanner.nextInt();

	        System.out.print("Enter room (1-5): ");
	        int room = scanner.nextInt();

	        if (isValid(floor, room)) {
	            if (hotel[floor - 1][room - 1] == 1) {
	                hotel[floor - 1][room - 1] = 0;
	                System.out.println("Check-out successful!");
	            } else {
	                System.out.println("Room already empty!");
	            }
	        } else {
	            System.out.println("Invalid floor or room number!");
	        }
	    }

	    // Validate input
	    public static boolean isValid(int floor, int room) {
	        return (floor >= 1 && floor <= 7) && (room >= 1 && room <= 5);
	    }
	}

