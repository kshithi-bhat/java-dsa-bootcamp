public class Swap {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;


        //swap n umbers 
        // int temp = a;
        // a=b;
        // b=temp;

        swap(a,b);

        System.out.println(a+ " "+b);

        String name = "Kshithi Bhat";
        changeName(name);
        System.out.println(name); 

       // System.out.println(naam);  //error cuz naam is only available in changeName function


        //out put is still kshithi because pass by value naam will end up pointing to 
    //     rahul after execution of the function , when method is called naam will be equal 
    //     to Kshithi both reference variables points to the same object "Kshithi" but in the next 
    //     step object " rahul" is created and naam point to it hence when name is printed 
    //     kshithi is printed 


    //object is created not changed 
     }


    static void changeName(String name){
        name = "Rahul Rana";
        // this function will also not change the name from kshithi bhat to rahul rana
    }

    static void swap(int a,int b){
        int temp = a;
        a=b;
        b=temp;
        System.out.println(a+ " "+ b);
        // this change will only be valid in this function scope only
        //call this function and print output , it wont swap
    }

    //Scoping : variables in a function cant be acccesed outside of it
}
