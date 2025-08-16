import java.util.Arrays;

public class ChangeValue{
    public static void main(String[] args) {
        int [] arr = {1,3,2,45,6};
        change(arr);
        System.out.println(Arrays.toString(arr));


    }

    static void change(int[] nums){
    nums[0] = 99;
    }

    //previously a new object was created , strings you cant modify, here array is being modified ir the same object is being modified
    //if you make a change to the object via this ref variable same object is changed
}

