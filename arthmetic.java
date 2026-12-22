import java.util.Scanner;
public class arthmetic{
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);

        System.out.println("Enter a number:");

        int a = sc.nextInt();

        System.out.println("Enter second number :");

        int b= sc.nextInt();
        float c= a/b;
        double d= a%b;

        System.out.println("Addition:"+(a+b));
        System.out.println("Subtraction:"+(a-b));
        System.out.println("MUltiplication:"+(a*b));
        System.out.println("Dividation:"+c);
        System.out.println("Percentege:"+d);
        


    
        
    }
}
