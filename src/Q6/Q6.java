package Q6;

import javax.swing.JFrame;
import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int w = sc.nextInt();
        int h = sc.nextInt();
        sc.nextLine();

        String title = sc.nextLine();

        JFrame f = new JFrame(title);
        f.setSize(w, h);
        f.setVisible(true);
    }
}