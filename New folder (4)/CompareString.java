import java.util.Scanner;
class CompareString{
public static void main(String arg[])
{
    String str1,str2;
    System.out.println("Enter two Strings:");
    Scanner in = new Scanner(System.in);

    str1 = in.nextLine();
    str2 = in.nextLine();

    if(str1.equals(str2))
    System.out.println("You entered Strings are Equal");
    else
    System.out.println("You entered Strings are Not Equal");
}
//OUTPUT*
//CompareString.java
//Enter two Strings: