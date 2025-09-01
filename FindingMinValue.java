package Arrays_in_DSA;

public class FindingMinValue {

    public static void main(String[] args) {
        int[] minVal = { 99, 92, 93, 76, 54, 50, 30 };
        int min = minVal[0];
        for (int i : minVal) {
            if (i < min) {
                min = i;
            }
        }
        System.out.println("Minimum Value is : " + min);
    }
}
