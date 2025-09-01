package Arrays_in_DSA;

public class SelectionSortImprove {
    public static void main(String[] args) {
        int[] arr = { 99, 92, 93, 76, 54, 50, 30 };
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
        for (int array : arr) {
            System.out.print(array + " ");
        }
    }
}
