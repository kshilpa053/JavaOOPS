package InheritencePractice;
//Single Level Inheritance Program in Java
public class Program1 {
    public static void main(String[] args) {
        b obj = new b();
        obj.methoda();
        obj.methodb();
    }
}

class a {
    public void methoda()
    {
        System.out.println("Base class method");
    }
}

class b extends a
{
    public void methodb()
    {
        System.out.println("Child class method");
    }
}