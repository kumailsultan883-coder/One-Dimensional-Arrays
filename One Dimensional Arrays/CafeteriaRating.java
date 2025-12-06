import java.util.Scanner;

public class CafeteriaRating {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int[] ratings = new int[10];  
        
        System.out.println("Enter ratings (1 to 10) from 10 students:");

        for (int i = 0; i < ratings.length; i++) {
            System.out.print("Rating " + (i + 1) + ": ");
            ratings[i] = sc.nextInt();

            if (ratings[i] < 1 || ratings[i] > 10) {
                System.out.println("Invalid rating! Enter a value between 1 and 10.");
                i--; // ask again
            }
        }

        int sum = 0;
        int max = ratings[0];
        int min = ratings[0];

        for (int r : ratings) {
            sum += r;
            if (r > max) max = r;
            if (r < min) min = r;
        }

        double average = (double) sum / ratings.length;

        System.out.println("\n--- Poll Summary ---");
        System.out.println("Total of ratings: " + sum);
        System.out.println("Average rating: " + average);
        System.out.println("Highest rating: " + max);
        System.out.println("Lowest rating: " + min);

        System.out.println("\nRatings entered:");
        for (int i = 0; i < ratings.length; i++) {
            System.out.println("Student " + (i + 1) + ": " + ratings[i]);
        }
    }
}
