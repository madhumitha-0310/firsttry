import java.util.Arrays;

public class RemoveDuplicatesManual {
    public static void main(String[] args) {
        int[] arr = {1, 2, 6,2, 3, 4, 4, 5};
        Arrays.sort(arr);  // Step 1: Sort the array
        int[] arr11 = {1, 2,2, 3, 4, 4, 5,6,6};
System.out.println(arr11.length);
        int[] temp = new int[arr.length];
        int j = 0;

        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i] != arr[i + 1]) {
                temp[j++] = arr[i];
            }
        }
        temp[j++] = arr[arr.length - 1]; // Add last element
        // Print unique elements
        for (int i = 0; i < j; i++) {
            System.out.print(temp[i]+ " ");
        }
    }
}
