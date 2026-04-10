import java.util.Scanner;

public class HotelReservationSystem {
static Scanner sc = new Scanner(System.in);
static int f,r = 0;
	public static void main(String[] args) {
		
		int hotel[][] = new int[7][5];
		boolean run = true;
		while(run) {
		System.out.print("=== HOTEL RESERVATION SYSTEM ===\r\n"
				+ "1. View Rooms\r\n"
				+ "2. Check In\r\n"
				+ "3. Check Out\r\n"
				+ "4. Exit\r\n"
				+ "Enter choice: ");
		int choice = sc.nextInt();
		
			switch (choice) {
			case 1: 
				viewRoom(hotel);
				break;
			case 2: 
				checkIn(hotel);
				break;
			case 3:	
				checkOut(hotel);
				break;
			case 4:
				System.out.println("Exiting system. Thank you for using");
				run = false;
				break;
			default:
				System.out.println("Invalid input. Please try again");
				break;
			}
		}
	}
	
	public static void viewRoom(int[][]hotel) {
		for (int i = 6; i>=0;i--) {
			System.out.print("Floor "+ (i+1) + ": ");
			for (int j=0; j <5; j++) {
				System.out.print("[" + hotel[i][j] + "]");
			}
			System.out.println();
		}
	}
	public static void checkIn(int hotel[][]) {
		System.out.print("Enter floor (1-7): ");
		f = sc.nextInt()-1;
		System.out.print("Enter room (1-5): ");
		r=sc.nextInt()-1;
		
		if (f>=0 && f<7 && r>=0 && r<5) {
			if(hotel[f][r] == 0) {
				hotel[f][r]= 1;
				System.out.println("Check-in successful");
			}else {
				System.out.println("Room is alread occupied");
			}
		} else {
			System.out.println("Invalid Floor or Room number");
			
		}
	}
	public static void checkOut(int hotel[][]) {
		System.out.print("Enter floor (1-7): ");
		f = sc.nextInt()-1;;
		System.out.print("Enter room (1-5): ");
		r=sc.nextInt()-1;;
		
		if (f>=0 && f<7 && r>=0 && r<5) {
			if(hotel[f][r] == 1) {
				hotel[f][r]= 0;
				System.out.println("Check-out successful");
			}else {
				System.out.println("Room is alread empty");
			}
		} else {
			System.out.println("Invalid Floor or Room number");
			
		}
	}

}
