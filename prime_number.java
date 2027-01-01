import java.util.Scanner;

public class prime_number{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of loop iterations: ");
        int n = sc.nextInt();
       for(int i=0;i<n;i++){
         if (i%2==0){
            System.out.println(i + " it is not  prime number");
         }
         else{
            System.out.println(i + " it is a prime number");
       }
       
        

    }
    
}
}