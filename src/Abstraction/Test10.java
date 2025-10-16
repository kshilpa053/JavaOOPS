package Abstraction;

public class Test10 {
    public static void main(String[] args) {
        J j = new J();
        j.m1();
    }
}
abstract class I{
    protected abstract void m1();
}
class J extends I {
    protected void m1(){
        System.out.println("One");
    }
}