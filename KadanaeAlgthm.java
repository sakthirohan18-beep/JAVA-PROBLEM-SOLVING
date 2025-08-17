
import java.util.Scanner;

class Kadaneeee{
    public int FindKadane(int []arr){
        int maxsoFar = arr[0];
        int currentSum = arr[0];

        for (int i = 0;i<arr.length;i++){
            maxsoFar = Math.max(arr[i],maxsoFar+arr[i]);
            currentSum = Math.max(maxsoFar,currentSum);
        }
        return currentSum;
    }
}
public class KadanaeAlgthm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the no of elements");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i]=scanner.nextInt();
        }
        Kadaneeee k = new Kadaneeee();
        int result =k.FindKadane(arr);
        System.out.println("the values present is "+result);
        }
}
