
import java.util.Scanner;

public class Main {
    static void displayBookingStatus(char[][] seats){
        int bookedSeats = 0;
        int unbookedSeats = 0;
        int totalSeats = seats.length * seats[0].length;
        double  occupancy = 0;
        for(int i = 0; i < seats.length; i++){
            for(int j = 0; j < seats[i].length; j++){
                if(seats[i][j] == 'X'){
                    bookedSeats++;
                }else {
                    unbookedSeats++;
                }
            }
        }
        occupancy = (double) (bookedSeats /totalSeats)*100;
        System.out.println("========================================");
        System.out.println("             BOOKING STATUS");
        System.out.println("========================================");
        System.out.println();
        System.out.println(" Total Seats       : " + totalSeats);
        System.out.println(" Booked Seats      : " + bookedSeats);
        System.out.println(" Available Seats   : " + unbookedSeats);
        System.out.println();
        System.out.println(" Occupancy Rate    : " + occupancy + "%");
        System.out.println();
        System.out.println("========================================");
        if (occupancy > 80) {
            System.out.println("Almost Full!");
        }

    }

    static int[] getSeatPosition(char[][] seats, Scanner sc) {
        System.out.println("Enter seat number:");
        int seatNumber = sc.nextInt();

        int row = seatNumber / 10;
        int col = seatNumber % 10;

        if (row < 1 || row > seats.length ||
                col < 1 || col > seats[0].length) {
            System.out.println("Invalid Seat Number");
            return null;
        }

        row--;
        col--;

        return new int[]{row, col};
    }

    static void displayMovies(String[] movieNames) {
        System.out.println("========== AVAILABLE MOVIES ==========");
        System.out.println();

        System.out.println("Movie No.       Movie Name");
        System.out.println("--------------------------------------");

        for (int i = 0; i < movieNames.length; i++) {
            System.out.println((i + 1) + "\t\t\t\t" + movieNames[i]);
        }

        System.out.println("======================================");
    }

    static void cancelBooking(char[][] seats, Scanner sc) {

        int[] positions = getSeatPosition(seats, sc);

        if (positions == null) {
            return;
        }

        int row = positions[0];
        int col = positions[1];

        if (seats[row][col] == 'X') {
            seats[row][col] = 'O';
            System.out.println("Seat Cancelled successfully!");
            displaySeats(seats);
        } else {
            System.out.println("Seat Is Free Already!");
        }
    }

    static void bookSeat(char[][] seats, Scanner sc) {

        int[] position = getSeatPosition(seats, sc);

        if (position == null) {
            return;
        }

        int row = position[0];
        int col = position[1];

        if (seats[row][col] == 'X') {
            System.out.println("Seat number is already booked");
        } else {
            seats[row][col] = 'X';
            System.out.println("Seat booked successfully!");
            displaySeats(seats);
        }
    }

    static void displaySeats(char[][] seats) {

        for (int k = 0; k < seats[0].length; k++) {
            System.out.print("   " + (k + 1));
        }

        System.out.println();

        for (int i = 0; i < seats.length; i++) {
            System.out.print("Row " + (i + 1) + " ");

            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(" " + seats[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[][] seats = new char[5][6];

        String[] movieNames = {
                "Superman", "Avatar", "Minecraft", "Inside Out", "F1"
        };

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }

        int choice;

        do {
            System.out.println("\n===== Cinema Ticket Booking System =====");
            System.out.println("1. Display Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show All Movies");
            System.out.println("5. Show Booking Status");
            System.out.println("0. Exit");


            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                break;
            }


            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displaySeats(seats);
                    break;

                case 2:
                    bookSeat(seats, sc);
                    break;

                case 3:
                    cancelBooking(seats, sc);
                    break;

                case 4:
                    displayMovies(movieNames);
                    break;

                case 5:
                    displayBookingStatus(seats);
                    break;

                case 0:
                    System.out.println("Thank you for using our Cinema System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
