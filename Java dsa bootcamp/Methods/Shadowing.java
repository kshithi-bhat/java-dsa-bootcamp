public class Shadowing {
    static int x=90; // this will be shadowed at line 6
    public static void main(String[] args) {
        System.out.println(x); //90
        int x; //shadowing doesnt begin here (declaration)
        System.out.println(x); //error says variable x might not be initialized
        x= 40; // scope begins when value is initialized
        System.out.println(x); //40 (can re initialize cuz its a function in a block)
        fun(); //90 , 40 is available only is main function so fun will consider the one defined inthe higher level its a diff method from main
    }

    static void fun() {
        System.out.println(x);  //no error 
    }
    }

