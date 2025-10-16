//package Abstraction;
//
//public class Test3 {
//
//}
//
//public abstract class A {
//    abstract void m1();
//    void m2(){
//        System.out.println("One");
//    }
//}
//public class B extends A {
//    void m2(){
//        System.out.println("Two");
//    }
//}
//public class Test {
//    public static void main(String[] args) {
//        B b = new B();
//        b.m2();
//    }
//}
//JAVA
//Copy code
//Ans: The abstract method m1() has been not implemented (overridden) in subclass B.
//        Therefore, we will get a compile-time error.