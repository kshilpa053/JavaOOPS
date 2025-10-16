package Abstraction;

public class Test13 {

    public static void main(String[] args) {
        L l = new L();
        l.m1();
    }
}

abstract class K {
    abstract void m1();
    K() {
        System.out.println("Hello");
    }
    static void m2() {
        System.out.println("Hello Java!");
    }
}
class L extends K{
    void m1(){
        K.m2();
    }
}