package Arrays_in_DSA;

import javax.swing.*;

public class BioData {
    public static void main(String[] args) {
        String name = args[0];
        String lName = args[1];
        String subject = args[2];
        String roll = args[3];
        // System.out.println("Name: " + name + "-" + lName);
        // System.out.println("Subject: " + subject);
        // System.out.println("Roll: " + roll);
        // System.out.println("Your Cnic is: " + args[4]);
        // System.out.println("Your Email Address is: " + args[5]);
        // System.out.println("Your Phone Number is: " + args[6]);
        JOptionPane.showInputDialog("Name: " + name + "-" + lName + "\nSubject: " + subject + "\nRoll: " + roll
                + "\nCnic: " + args[4] + "\nEmail: " + args[5] + "\nPhone: " + args[6]);
        JOptionPane.showMessageDialog(null, "Name: " + name + "-" + lName + "\nSubject: " + subject + "\nRoll: " + roll
                + "\nCnic: " + args[4] + "\nEmail: " + args[5] + "\nPhone: " + args[6]);
    }
}
