

public class Fibonacci {
    public static void main(String[] args) {
        // int a= 0;
        // int b= 1;
        // int n=7;
        // for(int i=2;i<=n;i++){
        //     int temp = a;
        //     a=b;
        //     b=b+temp;
            
        // }

        // System.out.println(b);


        int a=0;
        int b=1;
        int count=2;
        int n=6;

        while(count<=n){
            int temp = b;
            b=b+a;
            a=temp;
            count++;
        }
        System.out.println(b);
    }
}
