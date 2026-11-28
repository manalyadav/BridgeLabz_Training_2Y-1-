package Recursion.Basic;

public class FabonacciSeries {
    public static int fab(int n){
        //BaseCase
        if(n==0 || n==1){
            return n;
        }
        //RecursiveCase
        int small1=n-1;
        int small2=n-2;
        return small1+small2;
    }

    static void main(String[] args) {
        System.out.println(fab(5));
    }
}
