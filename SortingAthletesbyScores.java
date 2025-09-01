package Arrays_in_DSA;

public class SortingAthletesbyScores {
    public static void main(String[] args) {
        int[] scoreBoardArray = { 89, 76, 95, 82, 91, 88 };
        AthletesScore(scoreBoardArray);
        DisplayArray(scoreBoardArray);
    }

    public static void AthletesScore(int[] scoreBoardArray) {
        int size = scoreBoardArray.length;
        for (int i = 0; i < size; i++) {
            int minIndex = i;
            for (int j = i + 1; j < size; j++) {
                if (scoreBoardArray[j] > scoreBoardArray[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = scoreBoardArray[i];
            scoreBoardArray[i] = scoreBoardArray[minIndex];
            scoreBoardArray[minIndex] = temp;

        }
    }

    public static void DisplayArray(int[] arr) {
        for (int r : arr) {
            System.out.print(r + " ");
        }
    }
}
