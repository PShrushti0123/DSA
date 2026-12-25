import java.util.Scanner;

public class odd_evenSum {
    public static void main(String[] args){
          Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 numbers:");
      int oddsum=0;
     int evensum=0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Number " + i + ": ");
            int num = sc.nextInt();

        
        

          if(num%2==0){
                evensum+=num;
                System.out.print(num + " ");
               
            }
            else{
                oddsum+=num;
            System.out.print(num + " ");
            }


        }
         System.out.println("Current odd sum: " + oddsum);
            System.out.println("Current even sum: " + evensum);
        sc.close();
    }
}