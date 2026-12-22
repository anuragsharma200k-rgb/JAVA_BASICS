
import java.util.Scanner;

public class switch_case{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("--------Welcome To Your Calculator--------");
        System.out.println("Enter numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Enter your choise:");
        System.out.println("Addition:press:1");
        System.out.println("Substraction:press:2");
        System.out.println("Multiply:press:3");
        System.out.println("Divide:press:4");
        switch(sc.nextInt()){
            case 1:
                System.out.println("Your addition is :"+(a+b));
                break;
                case 2:
                System.out.println("Your substraction is:"+(a-b));
                break;
                case 3:
                System.out.println("your multipication is :"+a*b);
                break;
                case 4:
               System.out.println("your dividation is:"+a/b);
               break;
               default:
               System.out.println("Enter a valid choise");
               break;


        }
        
    }
}
