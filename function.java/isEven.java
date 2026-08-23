import java.util.*;
public class isEven {
    public static boolean  isEven(int num){
        boolean isEven = true;
        if(num % 2 == 0){
            isEven = true;
        }
        else{
            isEven = false;
        }
        return isEven;
    }

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        isEven(num);
        System.out.println("Is the number even? " + isEven(num));
    }
}
