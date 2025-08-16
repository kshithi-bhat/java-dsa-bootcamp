//collection of datatypes, a ds 

public class Main{
    public static void main(String[] args) {
        //srore 5 roll numbers
        int roll1 = 23;
        int roll2 = 33;
        int roll3 = 44;

        //syntax 
        // datatype[] variable name = new datatype[size];

        int[] rnos = new int[5];
        //or directly 
        int[] rnos2 = {23, 12, 45, 32, 15}; //catn mix and match data types in one array

        int[] ros; //compile time,declarartion of array, ros is getting defined in the stack

        ros = new int[5]; //run time => dynamic memory allocation, initializarion; here object is being created int he memory (heap)
        // if numbers not defined its {0.0.0.0..} by default
        //0 is printed

        // in c c++ block of array -> continuous memory allocation, in java no concept of pointers, depends on jvm if continuous or not, heap object are not continuous, dynamic memory allocation so may or not be continuous 
        //index : position
        // new: used to create an object (in heap memory)
        System.out.println(ros[1]);

        String[] arr = new String[4];
        System.out.println(arr[0]);
        //null is printed, special literal, cant declare null type.cant assign to int.
        //primitives stored in stack memory, all other objects heap memory
        
        // for (String element : arr){
        //     System.out.println(element);
        // }

    }
}