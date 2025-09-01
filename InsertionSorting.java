import javax.swing.JOptionPane;

class InsertionSorting {
    public static void main(String[] args) {
        System.out.println("Insertion of the element in sorted array from unsorted array: ");
        int[] arr = { 12, 11, 13, 5, 6 };
        int size = arr.length;
        for (int i = 1; i < size; i++) {
            int indexValue = i;
            int currentValue = arr[i];
            for (int j = i - 1; j >= 0; j--) {
                if (currentValue < arr[j]) {
                    arr[j + 1] = arr[j];
                    indexValue = j;

                } else {
                    break;
                }
            }
            arr[indexValue] = currentValue;
        }
        System.out.println("Sorted Array");
        for (int i : arr) {
            JOptionPane.showMessageDialog(null, "array" + i);
        }
    }
}