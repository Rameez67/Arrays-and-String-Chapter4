import java.util.*;

import javax.swing.JOptionPane;

class DataFamily {

    public static void bioData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter the name: ");
        String name = sc.nextLine();
        System.out.print("\nEnter the father name: ");
        String fName = sc.nextLine();
        System.out.print("\nEnter the Address: ");
        String address = sc.nextLine();
        System.out.print("\nEnter the Email: ");
        String email = sc.nextLine();
        System.out.print("Enter the Birth Of Place: ");
        String birthPlace = sc.nextLine();
        System.out.println("Waiting ...");
        // JOptionPane.showMessageDialog(null, "Name: " + name + "\nFather Name:" +
        // fName + "\nAddress: " + address
        // + "\nEmail: " + email + "\nBirth Of Place: " + birthPlace);
        System.out.println("Name: " + name + "\nFather Name:" + fName + "\nAddress: " + address
                + "\nEmail: " + email + "\nBirth Of Place: " + birthPlace);

    }

    public static void main(String[] args) {
        bioData();
    }
}