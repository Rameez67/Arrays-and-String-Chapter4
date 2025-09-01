package Arrays_in_DSA;

import javax.swing.*;

public class CalculatorOOp {
    String s1 = JOptionPane.showInputDialog("Enter the number for A");
    String s2 = JOptionPane.showInputDialog("Enter the number for B");
    int a = Integer.parseInt(s1);
    int b = Integer.parseInt(s2);

    public void calculationsAB() {
        JOptionPane.showMessageDialog(null,
                "Addition a+b: " + (a + b) + "\nSubtraction a-b: " + (a - b) + "\nMultiplications axb: " + (a * b)
                        + "\nDivision a/b: " + (a / b) + "\nSquare of axa: " + (a * a) + "\nCube of axaxa: "
                        + (a * a * a));
    }

    public static void main(String[] args) {
        CalculatorOOp obj = new CalculatorOOp();
        obj.calculationsAB();
    }
}
