
import java.util.*;
public class leapyear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        if (year% 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("It is a LEAP YEAR");
        } else {
            System.out.println("It is NOT a LEAP YEAR");
        }
    }
}

