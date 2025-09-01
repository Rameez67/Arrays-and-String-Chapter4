package Arrays_in_DSA;

public class BubbleSortedImprove {
    public static void main(String[] args) {
        int[] arr = { 43, 42, 45, 65, 224, 43, 21, 55, 22 };
        int n = arr.length;
        System.out.print("before sorting : ");
        for (int i : arr) {

            System.out.print(i + " ");
        }
        System.out.println();
        for (int i = 0; i < n - 1; i++) {
            boolean swap = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap = true;
                }

            }
            if (!swap) {
                break;
            }
        }
        System.out.print("After sorting : ");
        for (int i : arr) {

            System.out.print(i + " ");
        }
    }
}
