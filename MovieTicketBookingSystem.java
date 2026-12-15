import java.util.*;

class Movie {
    String name;
    int price;
    boolean[][] seats = new boolean[3][4];

    Movie(String name, int price) {
        this.name = name;
        this.price = price;
    }
}

class Booking {
    int id;
    String movie;
    int tickets;
    int total;

    Booking(int id, String movie, int tickets, int total) {
        this.id = id;
        this.movie = movie;
        this.tickets = tickets;
        this.total = total;
    }

    void display() {
        System.out.println("Booking ID: " + id);
        System.out.println("Movie: " + movie);
        System.out.println("Tickets: " + tickets);
        System.out.println("Total: Rs." + total);
    }
}

public class MovieTicketBookingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Movie[] movies = {
            new Movie("Avengers", 180),
            new Movie("Inception", 150),
            new Movie("Avatar", 200)
        };

        HashMap<Integer, Booking> bookings = new HashMap<>();

        PriorityQueue<Integer> waitingList = new PriorityQueue<>();

        int id = 1001;
        int choice;

        do {
            System.out.println("\n--- MOVIE BOOKING SYSTEM ---");
            System.out.println("1. Show Movies");
            System.out.println("2. Book Tickets");
            System.out.println("3. Search Booking");
            System.out.println("4. Waiting List");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {

                // Sorting
                Arrays.sort(movies,
                    Comparator.comparing(m -> m.name));

                for (Movie m : movies) {
                    System.out.println(m.name + " Rs." + m.price);
                }
            }

            else if (choice == 2) {

                for (int i = 0; i < movies.length; i++) {
                    System.out.println((i + 1) + ". " + movies[i].name);
                }

                System.out.print("Select movie: ");
                int n = sc.nextInt();

                if (n < 1 || n > movies.length) {
                    System.out.println("Invalid movie!");
                    continue;
                }

                Movie m = movies[n - 1];

                System.out.print("Enter tickets: ");
                int t = sc.nextInt();

                int available = 0;

                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 4; j++) {
                        if (!m.seats[i][j]) {
                            available++;
                        }
                    }
                }

                if (t <= 0) {
                    System.out.println("Invalid ticket quantity!");
                }

                else if (t > available) {
                    System.out.println("Seats not available!");
                    System.out.print("Enter waiting number: ");
                    waitingList.add(sc.nextInt());
                }

                else {

                    int count = 0;

                    for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 4; j++) {

                            if (!m.seats[i][j] && count < t) {
                                m.seats[i][j] = true;
                                count++;
                            }
                        }
                    }

                    int total = t * m.price;

                    Booking b = new Booking(
                        id, m.name, t, total);

                    bookings.put(id, b);

                    System.out.println("\nBooking Confirmed!");
                    b.display();

                    id++;
                }
            }

            else if (choice == 3) {

                System.out.print("Enter Booking ID: ");
                int search = sc.nextInt();

                if (bookings.containsKey(search)) {
                    bookings.get(search).display();
                } else {
                    System.out.println("Booking not found!");
                }
            }

            else if (choice == 4) {

                System.out.println("Waiting List:");

                while (!waitingList.isEmpty()) {
                    System.out.println(waitingList.poll());
                }
            }

        } while (choice != 0);

        System.out.println("Thank You!");

        sc.close();
    }
}