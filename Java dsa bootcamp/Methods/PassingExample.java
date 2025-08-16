public class PassingExample {
    public static void main(String[] args) {
        String name = "Kshithi Bhat";
        changeName(name);
        System.out.println(name);
        greet(name);
    }


    static void changeName(String naam){
        naam = "Rahu"
    }

    static void greet(String hesru){
        System.out.println("Hello " + hesru);
    }

    //parameter variable and the variable defined in the main function dont have to be named the same 
}
