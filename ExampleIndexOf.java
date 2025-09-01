public class ExampleIndexOf {

    public static void main(String[] args) {

        String data = "Hello, welcome to the world of Java!";
        int index = data.indexOf("Java", 20);
        System.out.println("Index of 'Java': " + index);
        for (int i = 0; i < data.length(); i++) {
            System.out.println("Character at index " + i + ": " + data.charAt(i));
        }
    }
}
