//Create an array of String variable and initialize the array with the namesof the months from jan to dec
//Create an array containing 12 random decimal values between 0.0 and 100.0.
//display the names of each month along with the corresponding decimal value.
//calculate and display the average of the decimal values.
public class MonthAverage {

    public void calculateAverage() {
        String[] months = { "January", "February", "March", "April", "May", "June", "July", "August", "September",
                "October", "November", "December" };
        double[] randomValues = new double[12];
        double sum = 0.0;
        for (int i = 0; i < months.length; i++) {
            randomValues[i] = Math.random() * 100;
            sum += randomValues[i];
            System.out.println(months[i] + " = " + randomValues[i]);
        }
        double average = sum / (months.length - 1);
        System.out.println("Average = " + average);

    }

    public static void main(String[] args) {
        MonthAverage obj = new MonthAverage();
        obj.calculateAverage();

    }
}
