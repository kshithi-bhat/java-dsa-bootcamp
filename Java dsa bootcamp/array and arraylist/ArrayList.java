import java.util.ArrayList;
import java.util.Scanner;

public class ArrayList {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        //Syntax
        ArrayList<Integer> list = new ArrayList<Integer>(10);


        // list.add(57);
        // list.add(57);
        // list.add(55);
        // list.add(57);
        // list.add(837);
        // list.add(57);
        // list.add(844);
        // list.add(57);
        // list.add(57);
        // list.add(8748);
        // list.add(383);
        // list.add(57);
        // list.add(837);
        // list.add(57);
        // list.add(844);
        // list.add(57);
        // list.add(57);
        // list.add(8748);
        // list.add(383);
        // list.add(57);
        // list.add(837);
        // list.add(57);
        // list.add(844);
        // list.add(57);
        // list.add(57);
        // list.add(8748);
        // list.add(383);
        

        // System.out.println(list.contains(38624));

        // list.set(0, 99); //0th index to 99

        // list.remove(2);
        // System.out.println(list); //internally calls toString , inherits object class

        for(int i = 0; i < 5; i++){
            list.add(in.nextInt());
        }

        for (int i = 0; i < 5; i++){
            System.out.println(list.get(i)); //pass index here , list[index] wont work here.
        }
        System.out.println(list); //cant be primitve


        //how exactly does it work without size being specified??
        //size is actually fixed internally but what happens is , lets say arraylist fills some amount
        //itll create a new arraylist of say double the size 
        //old elements are copied in new one
        //old one gets deleted
        //amortized time complexity O(1)
        // max(mingrowth, prefgrowth) + oldlength
        // mincapacity-oldcapacity -> mingrowth
        // oldcapacity >> 1 -> prefgrowth
    }
}  
