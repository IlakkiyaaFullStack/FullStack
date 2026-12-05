package FullStack.CoreJava.PrimitiveDataType;
class PrimitiveDataType{
    public static void main(String[] args) {
        //1. Integer(4)
        //4 bytes
        int a=4; 
        //8 bytes
        long l=49088;
        //2 bytes
        short s=2;
        //1 byte
        byte b=1;
        System.out.println("Int: "+a+" Long: "+l+" Short: "+s+" Byte: "+b);
        //2. Float(2)
        //4 bytes
        float f=4.86f;
        //8 bytes
        double d=909.3232;
        System.out.println("float: "+f+" "+"Double: "+d);

        //3.char
        //2 bytes
        char ch='a';
        System.out.println("character: "+ch);

        //4.boolean
        boolean bool= true;
        System.out.println("boolean: "+bool);

    }
}