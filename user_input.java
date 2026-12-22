import java.util.Scanner;
public class user_input{
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter a radius of circle:");
        int a = sc.nextInt();
        System.out.println("Enter pi value also:");
        float pi=sc.nextFloat();
        double area = (a*a)*pi;
        System.out.println("your area is :"+area);
        
    }
}