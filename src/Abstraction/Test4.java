//package Abstraction;
//
//public class Test4 {
//}
//public abstract class A {
//    abstract void m1();
//}
//public class B extends A {
//    private void m1(){
//        System.out.println("One");
//    }
//}
//public class Test {
//    public static void main(String[] args) {
//        B b = new B();
//        b.m1();
//    }
//}
//Ans: No, the code will not be compiled successfully because
//we cannot reduce the visibility of the inherited method from A.