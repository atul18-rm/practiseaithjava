import java.util.Scanner;
class SwapNumbers{
    public static void main(String arg[]){


        int x, y ;

        System.out.println("Enter a two number to sum:");
        Scanner in = new Scanner(System.in);

        x = in.nextInt();
        y = in.nextInt();

        System.out.println("Before Swapping\nx = "+x+"\ny = "+y);

        x = x + y;
        y = x - y;
        x = x - y;
        System.out.println("Swapping After\nx ="+x+"\ny = "+y);

    }
}