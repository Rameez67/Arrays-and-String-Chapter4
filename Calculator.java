package Arrays_in_DSA;

import javax.swing.*; //  7/3/2025

class Calculator {
    public static void main(String[] args) {
        String s1 = JOptionPane.showInputDialog("Enter any number for A");
        String s2 = JOptionPane.showInputDialog("Enter any number for B");

        int a = Integer.parseInt(s1);
        int b = Integer.parseInt(s2);
        System.out.println("Square of Your Number is: " + a * a);
        JOptionPane.showMessageDialog(null,
                "Cube of a is: " + a * a * a + "\n Square of B is:" + b * b + "\nAddition of a+b is: " + (a + b)
                        + "\nSubtraction of a-b is: " + (a - b) + "\nDivision is: " + (a / b) + "\nremainder is: "
                        + (a % b));

    }
}