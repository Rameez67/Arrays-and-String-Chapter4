package Arrays_in_DSA;

import javax.swing.*; // 7/3/2025

public class Calculation {
    public static void Addition() {
        JOptionPane.showMessageDialog(null, "Addition of a+b is:");
        String s1 = JOptionPane.showInputDialog("enter any number for A");
        String s2 = JOptionPane.showInputDialog("Enter any number for B");
        int a = Integer.parseInt(s1);
        int b = Integer.parseInt(s2);
        JOptionPane.showMessageDialog(null, "Addition of a+b is: " + (a + b));
    }

    public static void Subtraction() {
        JOptionPane.showMessageDialog(null, "Subtraction of c-d is :");
        String s1 = JOptionPane.showInputDialog("Enter any number for C");
        String s2 = JOptionPane.showInputDialog("Enter any number for D");
        int c = Integer.parseInt(s1);
        int d = Integer.parseInt(s2);
        JOptionPane.showMessageDialog(null, "Subtraction of c-d is : " + (c - d));
    }

    public static void Multiplication() {
        JOptionPane.showMessageDialog(null, "Multiplication of e*f is: ");
        String s1 = JOptionPane.showInputDialog("Enter any number for E");
        String s2 = JOptionPane.showInputDialog("Enter any number for F");
        int e = Integer.parseInt(s1);
        int f = Integer.parseInt(s2);
        JOptionPane.showMessageDialog(null, "Multiplication of e*f is: " + (e * f));
    }

    public static void Division() {
        JOptionPane.showMessageDialog(null, "Division of g/h is:");
        String s1 = JOptionPane.showInputDialog("Enter any number for G");
        String s2 = JOptionPane.showInputDialog("Enter any number for H");
        int g = Integer.parseInt(s1);
        int h = Integer.parseInt(s2);
        JOptionPane.showMessageDialog(null, "Division of g/h is: " + (g / h));

    }

    public static void Modulus() {
        JOptionPane.showMessageDialog(null, "Modulus of i%j is: ");
        String s1 = JOptionPane.showInputDialog("Enter any number for  I");
        String s2 = JOptionPane.showInputDialog("Enter Any number for J");
        int i = Integer.parseInt(s1);
        int j = Integer.parseInt(s2);
        JOptionPane.showMessageDialog(null, "Modulus of i%j is: " + (i % j));
    }

    public static void displayOperation() {
        JOptionPane.showMessageDialog(null, "Addition of a+b is: ");
    }

    public static void main(String[] args) {
        Addition();
        Subtraction();
        Multiplication();
        Division();
        Modulus();

    }
}
