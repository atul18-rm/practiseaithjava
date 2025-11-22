import java.util.Scanner;
class OddOrEven{
public static void main(String arg[])
{
    int x;
    System.out.println("Enter a Number:");
    Scanner in = new Scanner(System.in);

    x = in.nextInt();

    if(x % 2 == 0)
    System.out.println("You entered Number is Odd");
    else
    System.out.println("You entered number is Even");


//OUTPUT*
//OddOrEven.java

//Enter a Number:
//0
//You entered Number is Odd

    



}




}