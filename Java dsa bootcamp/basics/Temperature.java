import java.util.Scanner;


public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter temperature in Celsius");
        
        
        float celsius = sc.nextFloat();

        float farenheit = (celsius*(9.0f/5))+ 32;

        System.out.println(celsius + " Celsius in Farhenheit is : " + farenheit);
    }
}
