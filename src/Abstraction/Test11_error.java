//package Abstraction;
//
//public class Test11_error {
//}
//public abstract class A {
//    static abstract void m1();
//}
//public class B extends A {
//    void m1(){
//        System.out.println("One");
//    }
//}
//public class Test {
//    public static void main(String[] args) {
//        B b = new B();
//        b.m1();
//    }
//}
//Ans: No, compile-time error because
//we cannot set non-access modifiers with abstract method m1() in class A.