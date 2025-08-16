import java.util.Scanner;
public class Casecheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().trim().charAt(0); 


        // String word = "hello";
        // System.out.println(word.charAt(2));

        if(ch>='a'&&ch<='z'){
            System.out.println("Lower case");
        }else if(ch>='A'&&ch<='Z'){
            System.out.println("UpperCase");
        }else{
            System.out.println("neither");
        }
        System.out.println(ch);




    }
}
