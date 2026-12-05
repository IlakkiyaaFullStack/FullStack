package FullStack.Casting;

public class TypeCasting {
    public static void main(String[] args) {
        int i=257;
        short s=7;
        byte b=89;
        byte n=(byte)i;
        System.out.println("Range of byte converted modulo value "+n);
        long l=90009999;
        //explicit coercion
        int bi=(int)l;
        //implicit coercion
        int x=s;
        System.out.println("Explicit coercion: "+bi+" Implicit Coercion: "+s);
    }
    
}
