package InheritencePractice;

public class Program17 {
    public static void main(String[] args)
    {
        F f = new F();
        f.x = 20;
        f.y = 30;
        f.m1();
    }
}
class E
{
    int x;
    void m1() {
        System.out.println(x);
    }
}
class F extends E
{
    int y;
    void m1() {
        System.out.println(y);
    }
}
