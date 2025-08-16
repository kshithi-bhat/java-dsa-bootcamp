public class Scope {
    public static void main(String[] args) {
        
        int a = 10; 
        int b = 20;
        String name = "Kunal";
        {
            //int a = 70; //already initialized outside the block in the same method so you cant initialize again nut you can change the value
            a= 70; //reassign the og ref variable to another value
            System.out.println(a);
            int c = 99; // values initialized in the block stays in the block
            name = "Rahul";
            System.out.println(name);
        }
        System.out.println(a);
        System.out.println(name);
        //System.out.println(c);  //cannot be used outside the block
        int c =9; //can be initialized again outside the block, doesnt know c exists 

        //scoping for for loops
        for(int i = 0;i<4;i++){
            System.out.println(i);
            int num =90;
            a=1000;
        }
        //System.out.println(i); //error
        System.out.println(a);
    }
    //anything initialized outside can be used inside but anything initialized inside cant be used outside


    static void random (int marks){
        int num = 67;
        System.out.println(num);
        System.out.println(marks);
    }
} 
