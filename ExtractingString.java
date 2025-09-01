class ExtractingString {
    public static void main(String[] args) {
        String text = "To be ot not to be, that is the questions;" + "Whether tis nobier in the mind to suffer"
                + "The slings and arrows of outrageous fortune," + "Or to take arms against a sea of troubles,"
                + "and by opposing end them?";
        char seperator = ' ';
        int index = 0;
        int count = 0;
        do {
            ++count;
            ++index;
            index = text.indexOf(seperator, index);

        } while (index != -1);

        index = 0;
        int endIndex = 0;
        String[] sbStr = new String[count];
        for (int i = 0; i < count; i++) {
            endIndex = text.indexOf(seperator, index);
            if (endIndex == -1) {
                sbStr[i] = text.substring(index);
            } else {
                sbStr[i] = text.substring(index, endIndex);
            }
            index = endIndex + 1;
        }
        for (int i = 0; i < sbStr.length; i++) {
            System.out.println(sbStr[i]);
        }

    }
}