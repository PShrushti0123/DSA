import java.util.*;
public class prt_avg {
    public static int average(int a, int b, int c) {
        return (a + b + c) / 3;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers:");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        int avg = average(num1, num2, num3);
        System.out.println("Average of three numbers is: " + avg);
    }
    
}
