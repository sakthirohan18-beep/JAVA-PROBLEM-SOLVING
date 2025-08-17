import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveDuplicates {
    public static int[] removeDuplicates(int[] arr) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        
        int[] result = new int[set.size()];
        int i = 0;
        for (int num : set) {
            result[i++] = num;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 8, 9, 4, 9, 10};

        int[] uniqueArr = removeDuplicates(arr);
        System.out.println("Array after removing duplicates: " + Arrays.toString(uniqueArr));
    }
}

