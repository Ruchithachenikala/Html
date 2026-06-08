import java.util.*;

class ShiftTens {
    public static void main(String[] args) {
        int i, temp;
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        for (i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        int end = arr.length - 1;
        for (i = 0; i <= end; i++) {
            if (arr[i] % 10 == 0) {
                temp = arr[i];
                arr[i] = arr[end];
                arr[end] = temp;
                end--;
                i--;
            }
        }
        System.out.print("the new array is:");
        for (i = 0; i < 5;i++){ 
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}