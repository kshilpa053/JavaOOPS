package InheritencePractice;

public class Program8 {
    public static void main(String[] args) {
        Y y = new Y();
        System.out.println(y.x);//30
        X x = new X();
        System.out.println(x.x);//20
        X x2 = new Y();
        System.out.println(x.x);//20
    }
}

class X {
    int x = 20;
}
class Y extends X {
    int x = 30;
}
