import java.util.Scanner;
 
public class problemH {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        long A = sc.nextLong();
        long B = sc.nextLong();
 
        double X = (double) A / B;
 
        System.out.println("floor " + A + " / " + B + " = " + (long) Math.floor(X));
        System.out.println("ceil " + A + " / " + B + " = " + (long) Math.ceil(X));
        System.out.println("round " + A + " / " + B + " = " + Math.round(X));
    }
} 
    
