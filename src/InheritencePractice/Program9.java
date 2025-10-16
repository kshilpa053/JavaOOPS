package InheritencePractice;

public class Program9 {
    public static void main(String[] args)
    {
        Dad ob = new Son();
        ob.m1();
    }
}
class Dad
{
    private int x = 50;
    void m1() {
        System.out.println(x);
    }
}
class Son extends Dad {

}
