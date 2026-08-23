import java.util.*;

public class pos_or_neg {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int x = sc.nextInt();
      if (x >= 0) {
         System.out.println("The number is positive.");
      } else {
         System.out.println("The number is negative.");
      }
      sc.close();
   }
}
