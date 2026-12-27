import java.util.Scanner;
public class EVENODD_Check {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of loop times");
            int n = sc.nextInt();
            int even =0;
            int odd =0;

            for(int i=1;i<n;i++){
                if(i % 2 == 0){

                    even =+ i;
                }
                else{
                    odd =+i;
                }
            }
            System.out.println("The even terms is "+even);
            System.out.println("odd term is "+odd);
        }
    }
    

