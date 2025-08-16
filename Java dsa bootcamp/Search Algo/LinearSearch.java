import java.util.*;


public class LinearSearch {
    //start searching for the element until you find it
    public static int search(int[] arr, int target) {
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == target){
                System.out.println("Found!");
                break;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        search(arr, 5);
    }
}
