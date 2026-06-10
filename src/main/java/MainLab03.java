import javax.swing.*;
import java.util.Scanner;

import static javax.swing.JOptionPane.showMessageDialog;

public class MainLab03 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inUpperCase();
        inTitleFormat();
    }

    public static void inUpperCase() {
        String firstN;
        String lastN;
        firstN = JOptionPane.showInputDialog(null, "Enter firsts Name:");
        lastN = JOptionPane.showInputDialog(null, "Enter Last Name:");

        showMessageDialog(null, "FULL NAME: " + firstN.toUpperCase() + " " + lastN.toUpperCase());


    }

    public static void inTitleFormat() {
        String firstN;
        String lastN;
        firstN = JOptionPane.showInputDialog(null, "Enter firsts Name:");
        lastN = JOptionPane.showInputDialog(null, "Enter Last Name:");
        showMessageDialog(null, "FULL NAME: " + firstN.substring(0, 1).toUpperCase() + firstN.substring(1).toLowerCase() + " " + lastN.substring(0, 1).toUpperCase() + lastN.substring(1).toLowerCase());

    }

}
