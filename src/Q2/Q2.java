package Q2;

import javax.swing.JFrame;
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String first = sc.nextLine();

        System.out.print("Enter last name: ");
        String last = sc.nextLine();

        JFrame f = new JFrame(first + " " + last);

        f.setSize(400, 200);
        f.setVisible(true);
    }
}