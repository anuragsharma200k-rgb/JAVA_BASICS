import java.util.Scanner;
public class Reverse_of_loop {
    public static void main(String[]args){
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter number of time loops which you wants to run");
     int a = sc.nextInt();
     int b;
     for(int i=1;i<=a;i++){
      System.out.println(i);
    }
  System.out.println("<Reverse of loop is>");
    for(int i=a;i>0;i--){
        System.out.println(i);
    }

    }
    
}
