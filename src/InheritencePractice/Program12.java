package InheritencePractice;

public class Program12 {

    public static void main(String[] args)
    {
        S s = new S();
        s.m1();
    }
}

class P
{
    void m1() {
        System.out.println("m1 in class A");
    }
}
class R extends P
{
    void m1() {
        super.m1();
        System.out.println("m1 in class B");
    }
}
class S extends R
{
    void m1() {
        System.out.println("m1 in class C");
    }
}