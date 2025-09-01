class StringBufferObj {

    public static void main(String[] args) {
        StringBuffer aString = new StringBuffer("a stitch in time.");
        StringBuffer myString = null;
        myString = new StringBuffer("Many a mickle makes a Muckle.");
        myString = aString;

        // setLength also capacity of buffer.
        // myString.setLength(20);
        // append adds the strings
        myString.append("Many a mickle makes a Muckle.");
        StringBuffer proverb = new StringBuffer();
        proverb.append("Many ").append("hands").append("make").append("light").append("work");
        // Adding basic types.
        char[] text = { 'i', 's', ' ', 'e', 'x', 'a', 'c', 't', 'l', 'y' };
        myString.append(text, 2, 8);
        System.out.println(
                myString + "\n Length is: " + myString.length() + "\n Capacity Of Buffer is:" + myString.capacity());
        System.out.println(proverb);

    }
}