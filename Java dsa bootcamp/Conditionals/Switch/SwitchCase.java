import java.util.Scanner;
public class SwitchCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // String fruit = sc.next();

        // if(fruit.equals("mango")){
        //     System.out.println("king of fruits");
        // }
        // if(fruit.equals("apple")){
        //     System.out.println("a sweet red fruit");
        // }

        //repetitive so we use switch case



        //SWITCH CASE
        // switch(fruit){
        //     case "Mango":
        //     System.out.println("king of fruits");
        //     break;
        //     case "Apple":
        //     System.out.println("a sweet red fruit");
        //     break;
        //     case "Orange":
        //     System.out.println("Round fruit");
        //     break;
        //     case "Grapes":
        //     System.out.println("small fruit");
        //     break;
        //     default:
        //     System.out.println("please enter valid fruit");
        // }
            //if theres no break all the cases after the satisfied case gets executed 
            //cant have duplicate cases
            //neater syntax alt+enter

            //switch(blah){
            // case " " -> System.out.println("blah");
            //=||=
            // }



            //ENHANCED SWITCH CASE FORMAT
            int day = sc.nextInt();
            switch (day) {
                case 1 -> System.out.println("Monday");
                case 2 -> System.out.println("Tuesday");
                case 3 -> System.out.println("Wednesday");
                case 4 -> System.out.println("Thursday");
                case 5 -> System.out.println("Friday");
                case 6 -> System.out.println("Saturday");
                case 7 -> System.out.println("Sunday");
            }


            //what if we dont want the break to be there?
            //use 



            //MULTIPLE CASES ONE OUTPUT, WHEN U DONT WANNA BREAK WHEN NOT NECASSARY
            switch(day){
                case 1 ,2 ,3 ,4 ,5:
                 System.out.println("Weekday");
                break;
                case 6 ,7 :
                 System.out.println("Weekend");
                 break;
            }



            //NESTED SWITCH CASE


            






        
    }
}
