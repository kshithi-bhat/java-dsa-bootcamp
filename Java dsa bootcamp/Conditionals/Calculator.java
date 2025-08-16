import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        //Take input until user selects x or X
        int result=0;

        while(true){
            //take op as input 
            System.out.println("enter operand");
            char op = sc.next().trim().charAt(0);
        
            if(op=='+'||op=='-'||op== '*'||op=='/'||op=='%'){
                //take 2 num as input
                System.out.println("enter 2 numbers");
                int num1 = sc.nextInt();
                int num2 = sc.nextInt();

                if(op=='+'){
                    result = num1+num2;
                }
                 if(op=='-'){
                    result = num1-num2;
                }
                 if(op=='*'){
                    result = num1*num2;
                }
                 if(op=='/'){
                    if(num2!=0){
                    result = num1/num2;
                    }
                }

                if(op=='%'){
                    result = num1%num2;
                }

            }else if (op=='x'||op=='X') {
                    break;
            }else{
                System.out.println("Invalid operation");
            }
                System.out.println("Result: " +result);
            
            

        }
        


    }
}
