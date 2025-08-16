
import java.util.Arrays;


public class PassingFunctions {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(numbers));
        change(numbers); //numbers and arr pointing to the same object, thats why original value is changed
        //  MUTABLE ARRAYS , IMMUTABLE STRINGS
        System.out.println(Arrays.toString(numbers));
    }

    static void change(int[] arr){
        arr[0] = 99;
    }
}
