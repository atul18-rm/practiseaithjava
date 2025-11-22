import java.util.Scanner;

public class  GetInputFromUser{
    public static void main(String arg[]){

        int a;
        float b;
        String s;


        Scanner in = new Scanner(System.in);

        System.out.println("Enter a String:");
        s = in.nextLine();
        System.out.println("You entered a String"+s);

        System.out.println("Enter an a Integer:");
        a = in.nextInt();
        System.out.println("You entered an a Integer"+a);

        System.out.println("Enter a float:");
        b = in.nextFloat();
        System.out.println("You entered an a Float"+b);

         

    }
}