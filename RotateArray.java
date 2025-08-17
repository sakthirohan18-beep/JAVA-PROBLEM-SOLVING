
import java.util.Scanner;


// import java.util.Scanner;

// public class LeaderArray {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.println("Enter the no of elements present in it ");
//         int n = scanner.nextInt();

//         int[]arr = new int[n];
//         System.out.println("Enter " + n + " elements:");
//         for (int i = 0; i < n; i++) {
//             arr[i] = scanner.nextInt();
//         }

//         int maxright = arr[n-1];
//         StringBuilder leaders = new StringBuilder();
//         int sum = maxright;

//         for(int i=n-2;i>0;i--){
//             if(arr[i]>maxright){
//                 maxright = arr[i];
//                 sum += maxright;
//                 leaders.append(maxright).append(" ");            }
//         }        System.out.println("Leaders in the array: " + leaders.reverse().toString().trim());

//     }
// }

// public class SecondLargest{
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.println("enter the no of elements ");
//         int n = scanner.nextInt();

//         int[]arr = new int[n];
//         for (int i = 0; i < n; i++){
//             arr[i] =scanner.nextInt();
//         }
        
//         int left = 0;
//         int right = 1;
//         int largest = Math.max(arr[left], arr[right]);
//         int secondLargest = Math.min(arr[left], arr[right]);


//         while(right<n){
//            int current = arr[right];
//            if(current>largest){
//             secondLargest = largest;
//             largest = current;
//            } else if (current > secondLargest && current != largest) {
//             secondLargest = current;
//         }
//         left++;
//         right++;
//         } System.out.println("Largest: " + largest);
//         System.out.println("Second Largest: " + secondLargest);
//         }
//     }
import java.util.Scanner;

// public class FrequencyCounterArray {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter array size: ");
//         int n = sc.nextInt();

//         int[] arr = new int[n];
//         int[] freq = new int[1001]; // assuming elements are in range 0–1000

//         System.out.println("Enter elements:");
//         for (int i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//             freq[arr[i]]++;
//         }

//         System.out.println("Frequencies:");
//         for (int i = 0; i < freq.length; i++) {
//             if (freq[i] > 0) {
//                 System.out.println(i + " -> " + freq[i] + " time(s)");
//             }
//         }
//     }
// }
import java.util.*;

public class RotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Enter number of rotations: ");
        int k = sc.nextInt();
        k = k % n;

        System.out.println("Rotated array:");
        for (int i = k; i < n; i++) System.out.print(arr[i] + " ");
        for (int i = 0; i < k; i++) System.out.print(arr[i] + " ");
    }
}
