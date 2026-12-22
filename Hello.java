import java.util.Scanner;

public class Hello {

  public static void main(String[] args){

    Scanner anu = new Scanner(System.in);

    System.out.println ("Enter you name:");
    String string = anu.nextLine();
    System.out.println ("your name is-: " + string + "!");
    Scanner anu1 = new Scanner(System.in);
    System.out.println("Enter your age:");
    int age = anu1.nextInt();
   System.out.println("Your age is:" +age +"{}");




  }
}