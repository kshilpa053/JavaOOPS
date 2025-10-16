package Abstraction;

public class Test2 {
    public static void main(String[] args) {
        E e = new E();
        e.m1();
    }
}
abstract class D {
    abstract void m1();
}
class E extends D {
    void m1(){
        System.out.println("m1 in class B");
    }
}
//Yes, the code will be compiled successfully. The output is m1 in class B.