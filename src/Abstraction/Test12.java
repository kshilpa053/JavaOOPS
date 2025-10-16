//package Abstraction;
//
//public class Test12 {
//}
//public abstract class A {
//    abstract void m1();
//    abstract void m2();
//}
//public class B extends A {
//    void m1(){
//        System.out.println("One");
//    }
//    void m2(){
//        System.out.println("Two");
//    }
//    void m3() {
//        System.out.println("Three");
//    }
//}
//public class Test {
//    public static void main(String[] args) {
//        A a = new B();
//        a.m1();
//        a.m2();
//        a.m3();
//    }
//}
//Ans: No, compile-time error because we cannot
//call m3() method defined in class B.