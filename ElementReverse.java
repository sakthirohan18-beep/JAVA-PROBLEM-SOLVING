
import java.util.Arrays;
import java.util.Scanner;

public class ElementReverse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the element present ");
        String s1 = scanner.nextLine();
        
        System.out.println("Did the element present in it");
        String s2 = scanner.nextLine();
        System.out.println(s2.substring(2));

        String s3 = s1 + s1;
        if( s3.contains(s2)){
            System.out.println("Yes present in it");
        }else{
            System.out.println("no it is not present in it");
        }
    }
}


// // public class RotateArray{
// //     public static void main(String[] args) {
// //         Scanner scanner = new Scanner(System.in);
// //         System.out.println("Enter the string");
// //         String s1 = scanner.nextLine();
// //         int k = 2;

// //          String left = s1.substring(k)+ s1.substring(0,k);
// //          System.out.println("Left rotation " + left );

// //          String right = s1.substring(s1.length() - k) + s1.substring(0, s1.length() - k);
// //          System.out.println("RIght rotation " + right );

// //     }
// // }

// // public class Anagram {
// //     public static void main(String[] args) {
// //         Scanner scanner = new Scanner(System.in);
// //         System.out.println("Enter the string");
// //         String s1 = scanner.nextLine();

// //         System.out.println("Enter the string");
// //         String s2 = scanner.nextLine();

// //         char [] a = s1.toCharArray();
// //         char [] b = s2.toCharArray();

// //         Arrays.sort(a);
// //         Arrays.sort(b);

// //         if(Arrays.equals(a,b)){
// //             System.out.println("yes it is anagram");
// //         }else{
// //             System.out.println("no it is not an anagram present ");
// //         }

// //     }
// // }

// public class PermutationCheck {
//     public static void main(String[] args) {
//         String s1 = "abcde";
//         String s2 = "edcba";

//         if (s1.length() != s2.length()) {
//             System.out.println("No, different lengths.");
//             return;
//         }

//         int[] count = new int[256];

//         for (int i = 0; i < s1.length(); i++) {
//             count[s1.charAt(i)]++;
//             count[s2.charAt(i)]--;
//         }

//         for (int i : count) {
//             if (i != 0) {
//                 System.out.println("Not a permutation.");
//                 return;
//             }
//         }
//         System.out.println("Yes, it's a permutation.");
//     }
// }
