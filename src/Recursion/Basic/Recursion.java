package Recursion.Basic;

public class Recursion {
    public static void printDec(int n){
        //Base Case
        if (n==1){
            System.out.print(n+" ");
            return;
        }

        //Recursive Work
        System.out.print(n+" ");
        printDec(n-1);
    }
    public static void printIec(int n){
        //Base Case
        if (n==1){
            System.out.print(n+" ");
            return;
        }

        //Recursive Work
        printIec(n-1);
        System.out.print(n+" ");
    }

    static void main(String[] args) {
        printIec(5);
        System.out.println();
        printDec(5);
    }
}
