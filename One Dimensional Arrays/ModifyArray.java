import java.util.Scanner;

public class ModifyArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];

        // Input 10 elements from user
        System.out.println("Enter 10 integer values:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        // Pass array to modify()
        modify(arr);

        // Print updated array in main()
        System.out.println("\nUpdated array elements (multiplied by 3):");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Element " + (i + 1) + ": " + arr[i]);
        }
    }

    // Function to modify array values
    public static void modify(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = array[i] * 3;  // multiply each value by 3
        }
    }
}
