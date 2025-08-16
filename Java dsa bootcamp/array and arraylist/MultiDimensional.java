import java.util.*;

public class MultiDimensional {
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            int[][] arr = new int[3][3];
            System.out.println(arr.length); //will print 3
            //input 

            for (int row=0; row < arr.length; row++){
                for(int col = 0; col < arr[row].length; col++){
                arr[row][col] = in.nextInt();

                }
            }
            for (int row=0; row < arr.length; row++){
                for(int col = 0; col < arr[row].length; col++){
                System.out.print(arr[row][col] + " ");
                

                }
                System.out.println();
            }

            for (int row = 0; row < arr.length; row++){
                System.out.println(Arrays.toString(arr[row]));
            }

            for (int[] a : arr){
                System.out.println(Arrays.toString(a));
            }
        }

        //int [][] arr = new int[3][]; // mandatory to define rows
        //int[][] arr2D ={
            // {1,2,3}, //0th input
            // {4,5,6},
            // {7,8,9,10} //2nd index -> arr2D[2] ={7,8,9,10}
        // }; //array of arrays, size of 4th array is different still no error
        // whys column size not necessary? because in heap memory its enough if number of arrays is present


    }
}
