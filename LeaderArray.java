import java.util.Scanner;

public class LeaderArray {

    public static void LeaderPresent(int[] arr) {
        int n = arr.length;
        int MaxRight = arr[n - 1];  
        System.out.print("The leaders are: " + MaxRight + " ");

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] > MaxRight) {
                MaxRight = arr[i];
                System.out.print(MaxRight + " ");
            }
        }
        System.out.println(); 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of elements:");
        int N = scanner.nextInt();
        int[] arr = new int[N];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < N; i++) {
            arr[i] = scanner.nextInt();
        }

        LeaderPresent(arr);
    }
}
