
import java.util.Scanner;

public class resturant_bill{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter bill amount: ");
        double bill = sc.nextDouble();
        System.out.println("Enter Tip amount: ");
        double tippercent= sc.nextDouble();
        System.out.println("Enter number of person: ");
        int person = sc.nextInt();
        double a = bill*(tippercent/100);
        double b =a + bill;
        double c= b/person;
        System.out.println("----This is your bill---- ");
        System.out.println("Tip: "+a);
        System.out.println("Total: "+b);
        System.out.println("Per person: "+c);
    }
    
}
