// You are a teacher organizing a school event where students need to stand in a line based on their heights (shortest to tallest). You have the heights of all the students in a list, but they are not sorted. 
// Use Bubble Sort to sort the heights in ascending order.
package Arrays_in_DSA;

public class OrganizingStudentsbyHeight {

    public static void main(String[] args) {
        int[] arr = { 150, 165, 145, 170, 155, 160 };
        OrganizingStudentsbyHeight obj = new OrganizingStudentsbyHeight();
        obj.StudentHeight(arr);
        DisplayHeight(arr);
    }

    public void StudentHeight(int[] height) {
        int size = height.length;
        for (int i = 0; i < size - 1; i++) {
            boolean swap = false;
            for (int j = 0; j < size - 1; j++) {
                if (height[j] > height[j + 1]) {
                    int temp = height[j];
                    height[j] = height[j + 1];
                    height[j + 1] = temp;
                    swap = true;
                }
            }
            if (!swap) {
                break;
            }
        }

    }

    public static void DisplayHeight(int[] height) {
        for (int Heightsrr : height) {
            System.out.print(Heightsrr + " ");
        }
    }
}
