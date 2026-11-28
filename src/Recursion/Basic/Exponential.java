package Recursion.Basic;

public class Exponential {
    public static int power(int p, int q){
        //BaseCase
        if(q==0){
            return 1;
        }
        //RecursiveWork
        int small = power(p,q-1);
        return p*small;
    }

    static void main(String[] args) {
        System.out.println(power(5,3));
    }
}