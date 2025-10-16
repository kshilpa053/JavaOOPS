package InheritencePractice;

public class Program13 {
    public static void main(String[] args) {
        V v = new V();
        v.m1();
    }

}

class T
{
    void m1() {
        System.out.println("m1 in class A");
    }
}
class U extends T
{
    void m1() {
        super.m1();
        System.out.println("m1 in class B");
    }
}
class V extends U
{
    void m1() {
        System.out.println("m1 in class C");
        super.m1();
    }
}