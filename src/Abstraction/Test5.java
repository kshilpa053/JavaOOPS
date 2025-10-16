package Abstraction;

public class Test5 {
    public static void main(String[] args) {
        H h = new H();
        h.m1();
    }
}
abstract class G {
    abstract void m1();
}
class H extends G {
    protected void m1(){
        System.out.println("One");
    }
}
