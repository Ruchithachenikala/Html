import java.util.*;

public class TwoMissingValues {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] arr = new int[n - 2];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n - 2; i++) {
            arr[i] = sc.nextInt();
        }

        boolean[] present = new boolean[n + 1];

        for(int i = 0; i < arr.length; i++) {
            present[arr[i]] = true;
        }

        System.out.println("Missing values are:");
        for(int i = 1; i <= n; i++) {
            if(!present[i]) {
                System.out.print(i + " ");
            }
        }
    }
}