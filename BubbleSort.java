package Arrays_in_DSA;

public class BubbleSort {
    public static void main(String[] args) {

        int[] arr = { 99, 92, 93, 76, 54, 50, 30 };
        int nth = arr.length;
        for (int i : arr) {
            System.out.print(i + " ");

        }
        System.out.println();
        for (int i = 0; i < nth - 1; i++) {
            for (int j = 0; j < nth - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }

            }
        }
        for (int i : arr) {
            System.out.print(i + " ");
        }

    }
}
