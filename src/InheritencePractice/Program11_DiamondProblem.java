////
//
//Ans: In the above code, every class has m1() method with the same signature thus Class B is overriding A’s m1() method and Class C is overriding Class B’s m1() method.
//
//Now, it is possible for class B and class C to call their super class’s m1() method by using super.m1() call.
//
//        But here, the question is asking to invoke A’s m1() method from Class C, which is not possible because it violates the OOPs concept in Java and also not super.super in java.
//
//Since Java does not allow multiple inheritance, that means C can see only one superclass which will have just one m1() method implementation. C can never see A’s m1() method.
//
//We also call this scenario as the Diamond Problem of Multiple Inheritance. The only way to call A’s m1() method from Class C is if Class B and class C call super.m1() method in its m1() implementation.