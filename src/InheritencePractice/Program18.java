package InheritencePractice;

public class Program18 {
    public static void main(String[] args) {
        H h = new H();
        h.x = 20;
        h.y = 30;
        h.m1();
    }
}
class G
{
    int x;
    void m1() {
        System.out.println(x);
    }
}
class H extends G
{
    int y;
    void m1() {
        super.x = y - 1;
        System.out.println(y+ " " +x);
    }
}
