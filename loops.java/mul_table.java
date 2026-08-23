import java.util.*;
public class mul_table {
    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
  System.out.println("Enter a number u want multiple of:");
  int n = sc.nextInt();
  for(int i=1;i<=10;i++){
    System.out.println(n+" * "+i+" = "+(n*i));
  }
}
}