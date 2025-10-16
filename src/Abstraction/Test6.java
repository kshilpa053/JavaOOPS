//package Abstraction;
//
//public class Test6 {
//}
//public abstract class A {
//    public abstract void m1();
//}
//public class B extends A {
//    protected void m1() {
//        System.out.println("One");
//    }
//}
//public class Test {
//    public static void main(String[] args) {
//        B b = new B();
//        b.m1();
//    }
//}
//Ans: No, compile-time error because we cannot
//reduce the visibility of inherited method m1() from A.