import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
         //when you dont know how many arguements/inputs youll pass
        fun(2,3,4,5,6,45,77,26,65);
        //takes all inputs and internally store it in an array
        //length is not fixed , 0 or more arguements  can be passed 


        multiple(2,3,"hello","hi","apple");
        demo("Kunal","Rahul");
        //demo(); //error cuz wont be able to deice which demo to be used, overloading in varargs () shouldnt be empty
    }

    static void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }

    static void demo (String ...v){
        System.out.println(Arrays.toString(v));
    }
    //what if you want mixed arguemnts 
    static void multiple(int a, int b, String ...v){

    }

    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }
}
