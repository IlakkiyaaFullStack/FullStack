package FullStack.Operators;

public class Operators {
    public static void main(String[] args) {
        int n1=10;
        int n2=19;
        //add
        int r=n1++;
        int b=++n1;
        System.out.println("Post increment: "+r+" Pre-increment: "+b);

        //Relational operator: >=,<=,==,!=
        boolean g=(n1>n2);
        System.out.println("Relational operator: "+g);

        //logical operator: &&,||,!
        boolean h=(n1>n2) || (n1<20);
        System.out.println("Logical operator: "+h);
    }
    
}
