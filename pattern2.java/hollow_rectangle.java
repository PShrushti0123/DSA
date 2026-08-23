public class hollow_rectangle {

public static void hlw_rec(int totrows,int totclms){
    for(int i = 1; i<=totrows; i++){
        for (int j = 1; j<=totclms; j++){
            if(i==1|| i==totrows||j==1||j==totclms){
                System.out.print("*");
            
            }
            else{
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}

public static void main(String args[]){
    hlw_rec(6, 5);
}

}