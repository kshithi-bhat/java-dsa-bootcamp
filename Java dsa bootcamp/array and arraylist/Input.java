import java.util.Arrays;
import java.util.Scanner;

public class Input{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //array of primitives 
        int[] arr = new int[5];
        arr[0] = 23;
        arr[1] = 45;
        arr[2] = 67;
        arr[3] = 543;
        arr[4] = 12;
        System.out.println(arr[3]);

        for(int i = 0; i < arr.length; i++){
            arr[i] = in.nextInt();
        }

        System.out.println(Arrays.toString(arr));// converts arr to strings, prints with [] and commas



        // for(int i = 0; i < arr.length; i++){
        //     System.out.print(arr[i] + " ");
        // }

        //can use enhanced for loop
        // for(int num : arr){ //for every element in array print the element, for each loop
        //     System.out.print(num + " "); // here num represents every element in the array
        // }
        

        //System.out.println(arr[5]); // says exception index out of bound, onlt 5 elements are there
        //array of objects 
        String[] str = new String[4];
        for(int i = 0; i < str.length; i++){
            str[i] = in.nextLine();
        }

        System.out.println(Arrays.toString(str)); //stack memory - str, heap memory - [*,*,*,*] each pointing to aa bb cc dd present in the heap memory
    //str[1] = "kshithi"; //str[1] is pointing to "kshithi" in the heap memory

    //in java theres only call by value , when we pass an objects reference to a method, we are passing the reference by value (copy of the reference that will point to the same object)
    //multidimensional arrays 
    }

    
}