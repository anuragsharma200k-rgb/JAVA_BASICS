
import java.util.Scanner;

public class hypotenues_of_triagle {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first side of triangle:");
        double x= sc.nextDouble();
        System.out.print("Enter the Second side of triagle : ");
        double y = sc.nextDouble();
        double z= Math.sqrt((x*x)+(y*y));
      System.out.println("The hyupotenues of triangle is: "+z);

    }
    
}
