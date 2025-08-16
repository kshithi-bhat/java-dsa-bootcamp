import java.util.Scanner;
public class Occur {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a huge number");
        int number = sc.nextInt();
        System.out.println("enter the number of which we should find the total times of occurance");
        int n = sc.nextInt();
        int count=0;
        

        while(number>0){
            int rem = number%10;
            if(rem==n){
                count++;
            }
            number=number/10;
            
        }

        System.out.println("occurence : " + count);
    }
}
