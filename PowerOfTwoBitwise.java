
// import java.util.Scanner;

// public class VehicleCheck {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.println("enter the total no of vehicles");
//         int TotalVehicle = scanner.nextInt();
//         System.out.println("enter the total no of wheels ");
//         int TotalWheel = scanner.nextInt();

//         int y =(TotalWheel - 2*TotalVehicle)/2;
//         int x = TotalVehicle - y;
//         System.out.println("The two wheeler present in this :"+x);
//         System.out.println("The four wheeler present in this :"+y);
//         if (x >= 0 && y >= 0 && TotalWheel % 2 == 0) {
//             System.out.println("Number of Two-Wheelers (Bikes): " + x);
//             System.out.println("Number of Four-Wheelers (Cars): " + y);
//         } else {
//             System.out.println("Invalid Input! The given numbers do not represent valid vehicles.");
// //         }
// //     }
// // }
// import java.util.Scanner;

// public class SumOfDigitsMath {
//     public static int digitalRoot(int n) {
//         return (n == 0) ? 0 : 1 + (n - 1) % 9;
//     }

//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.print("Enter a number: ");
//         int n = scanner.nextInt();

//         int result = digitalRoot(n);
//         System.out.println("Sum of digits until single digit: " + result);

//         scanner.close();
//     }
// }


import java.util.Scanner;

public class PowerOfTwoBitwise {
    public static boolean isPowerOfTwo(int n) {
        return (n > 0) && ((n & (n - 1)) == 0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();

        System.out.println("Is Power of Two? " + isPowerOfTwo(n));

        scanner.close();
    }
}
