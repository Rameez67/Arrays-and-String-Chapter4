package Arrays_in_DSA;

public class CountSwaps {
    public static void main(String[] args) {
        int count = 0;
        int[] arr = { 6, 2, 8, 1, 3 };
        int size = arr.length;
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - 1 - i; j++) {

                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    count++;
                }
            }

        }
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println("\nIt Swaps " + count + " times");
    }
}
