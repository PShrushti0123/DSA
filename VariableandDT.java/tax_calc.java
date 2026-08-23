
import java.util.Scanner;
public class tax_calc {
    public static void main (String args[]){
     Scanner Sc = new Scanner(System.in); 
     System.out.println("Enter the price of pen");
        float pen = Sc.nextFloat();
System.out.println("Enter the price of pencil");
        float pencil = Sc.nextFloat();
        System.out.println("Enter the price of eraser");
        float eraser = Sc.nextFloat();
        float total = (pen + pencil + eraser);
        System.out.println("Total Bill with GST is: " + total);
        float gst = (float)(total * 0.18f) + total;
        System.out.println("Total Bill with GST is: " + gst);
        Sc.close();
      }
    }

