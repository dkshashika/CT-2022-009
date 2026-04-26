package Q5;

import java.time.LocalDate;

public class Q5 {
    public static void main(String[] args) {
        LocalDate d = LocalDate.now();
        System.out.println(d.getDayOfWeek() + ", " + d.getMonth() + " " + d.getDayOfMonth() + ", " + d.getYear());
    }
}