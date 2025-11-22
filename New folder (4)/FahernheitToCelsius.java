import java.util.*;

class FahernheitToCelsius{


    public static void main(String arg[]){


        float temperature;
        Scanner in = new Scanner(System.in);

        System.out.println("enter tamperature in Fahrenheit");
        temperature = in.nextInt(); 
        temperature = ((temperature - 32)*5)/9;

        System.out.println("temperature in celsius = " + temperature);
        }
}