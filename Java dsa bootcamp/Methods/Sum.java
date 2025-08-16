import java.util.Scanner;

public class Sum{

    
    public static void main(String[] args) {
        //Q: Take input 2 numbers and print the sum

        int ans = sum1();
        System.out.println(ans);
        sum();
        int answer = sum2(2,4);
        System.out.println(answer);
        }


    //accesss modifiers 
    /*
     * return type() {
     * //body
     * return statement;
     * }
     */


   static void sum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number 1");
        int num1 = sc.nextInt();
        System.out.println("enter number 2");
        int num2 = sc.nextInt();
        int sum = num1+ num2;
        System.out.println("the sum = " + sum);
    }

    static int sum1(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number 1");
        int num1 = sc.nextInt();
        System.out.println("enter number 2");
        int num2 = sc.nextInt();
        int sum = num1+ num2;
        return sum;
        //anything after this (return) wont be accessed wont execute/error after return khatam
    }

    //with parameters
    static int sum2(int a,int b){
        int num = a+b;
        return num;
    }
}