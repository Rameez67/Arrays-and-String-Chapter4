public class ArrayFromStringObj {

    public static void main(String[] args) {
        String text = "To be or not to be";
        char[] textArray = text.toCharArray();
        for (int i = 0; i < textArray.length; i++) {
            System.out.println(textArray[i]);
        }
        System.out.println("getChars() method:");
        char[] textChars = new char[3];
        text.getChars(9, 12, textChars, 0);
        for (char c : textChars) {
            System.out.println(c);
        }
    }
}
