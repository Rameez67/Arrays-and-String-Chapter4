public class ExampleExcitingIndex {

    public static void main(String[] args) {

        String text = "To be ot not to be, that is the questions;" + "Whether tis nobier in the mind to suffer"
                + "The slings and arrows of outrageous fortune," + "Or to take arms against a sea of troubles,"
                + "and by opposing end  them?";
        int andCount = 0;
        int theCount = 0;
        int index = -1;
        String andStr = "and";
        String theStr = "the";
        index = text.indexOf(andStr);
        while (index >= 0) {

            ++andCount;
            index += andStr.length();
            index = text.indexOf(andStr, index);

        }
        index = text.lastIndexOf(theStr);
        while (index >= 0) {
            ++theCount;
            index -= theStr.length();
            index = text.lastIndexOf(theStr, index);

        }
        System.out.println("Count and: " + andCount);
        System.out.println("Count the: " + theCount);
    }
}
