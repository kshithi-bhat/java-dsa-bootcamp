import java.util.Scanner;


public class NestedSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int empID = sc.nextInt();
        String department = sc.next();

        switch (empID){
            case 1:
            System.out.println("Kshithi Bhat");
            break;
            case 2:
            System.out.println("Rahul Sharma");
            break;
            case 3:
            System.out.println("Employee number 3");
            switch(department){
                case "IT":
                System.out.println("IT Department");
                break;
                case "Management" :
                System.out.println("Managemnt department");
                break;
                default:
                System.out.println("No dept");
                break;
            }
            break;
            default:
            System.out.println("Enter correct employee ID");
        }
    }
    
}
