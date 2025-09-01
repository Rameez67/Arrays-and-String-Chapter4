package Arrays_in_DSA;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = { 99, 92, 93, 76, 54, 50, 30 };
        SelectionSort obj = new SelectionSort();
        obj.selectionSort(arr);
        obj.DisplayArray(arr);

    }

    public void selectionSort(int[] arr) {

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int minValue = arr[minIndex];
            for (int k = minIndex; k > i; k--) {
                arr[k] = arr[k - 1];
            }
            arr[i] = minValue;
        }

    }

    public void DisplayArray(int[] arr) {
        for (int i : arr) {
            System.out.print(i + "  ");
        }
    }
}
