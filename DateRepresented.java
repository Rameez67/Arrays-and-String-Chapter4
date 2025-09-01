//Set up an array of ten String variable each containing an arbitrary string of the form month/date/year for  
//example  10/29/99.Analyze each element in the array and output the date represented in the form 29th october 1999.

public class DateRepresented {

    static String getMonthName(int month) {
        String[] months = { "January", "February", "March", "April", "May", "June", "July", "August", "September",
                "October",
                "November", "December" };
        return months[month - 1];
    }

    static String getDaySuffixWithName(int day) {
        if (day >= 11 && day <= 13) {
            return day + "th";

        }
        switch (day % 10) {
            case 1:
                return day + "st";
            case 2:
                return day + "nd";
            case 3:
                return day + "rd";
            default:
                return day + "th";
        }

    }

    static int getYearName(int year) {
        if (year >= 0 && year <= 25) {
            return 2000 + year;
        } else {
            return 1900 + year;
        }
    }

    static int toInt(String numStr) {
        int value = 0;
        for (int i = 0; i < numStr.length(); i++) {
            char c = numStr.charAt(i);
            value = value * 10 + (c - '0');

        }
        return value;
    }

    public static void main(String[] args) {
        String[] dates = { "12/23/00", "09/17/22", "10/29/99", "01/01/25", "02/14/22", "03/15/21", "04/20/20",
                "05/25/19", "06/30/18", "07/04/17" };

        for (String date : dates) {
            int firstSlash = date.indexOf("/");
            int lastSlash = date.lastIndexOf("/");

            String monStr = date.substring(0, firstSlash);
            String dayStr = date.substring(firstSlash + 1, lastSlash);
            String yearStr = date.substring(lastSlash + 1);

            int month = toInt(monStr);
            int day = toInt(dayStr);
            int year = toInt(yearStr);

            String formatted = getDaySuffixWithName(day) + " " + getMonthName(month) + " " + getYearName(year);

            System.out.println(date + " ---> " + formatted);

        }
    }
}
