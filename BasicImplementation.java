package Arrays_in_DSA;

public class BasicImplementation {
    public static void main(String[] args) {
        int[] array = { 5, 3, 8, 4, 2 };
        basicascending(array);
    }

    public static void basicascending(int arr[]) {
        int size = arr.length;
        for (int i = 0; i < size - 1; i++) {
            int minIndex = i;
            for (int j = 0; j < size - i - 1; j++) {
                if (arr[j + 1] < arr[j]) {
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
