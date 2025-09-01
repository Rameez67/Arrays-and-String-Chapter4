//Write a program that setups a String variable containing a para of text of your choice .Extract the words from
//the text and sort them into alphabetical order. Display the sorted list of words.you could use a simple sorting
//method called the bubble sort.To sort an array into ascending order the process as follows.
//sorting  with the first element in the array compare successive element (0 and 1,1 and 2,2 and 3) and so on
class SortingStringArray {
    public static void main(String[] args) {
        String text = "This is a sample paragraph containing several words for sorting";
        // String[] words = text.split(" ");
        String[] words = new String[text.length() - 1];
        for (int i = 0; i < text.length() - 1; i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch >= 'z') {
                words[i] = String.valueOf(ch);
            } else {
                words[i] = String.valueOf(ch);
            }

        }
        bubbleSort(words);
        for (String word : words) {
            System.out.println(word);
        }
    }

    public static void bubbleSort(String[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    // Swap arr[j] and arr[j+1]
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}