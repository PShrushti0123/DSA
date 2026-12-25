import java.util.*;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
    int orgNum=num;
       int rev=0;
       while(num!=0){
        rev=rev*10 +num%10;
        num=num/10;
       }
       System.out.println("Reversed number: " + rev);

       if(rev==orgNum){
        System.out.println("The number is a palindrome.");
       }
       else{
        System.out.println("The number is not a palindrome.");
       }
    }
}
