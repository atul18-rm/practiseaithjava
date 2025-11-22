import java.util.Scanner;
public class AddTwoNumbers{

public static void main(String arg[])
 {

    int x ,y, z;
    System.out.println("Enter a two Numbers to add:");
    Scanner in  = new Scanner(System.in);

    x = in.nextInt();
    y = in.nextInt();
    z = in.nextInt();

    System.out.println("Sum of entered integers is = "+z);
 }
}