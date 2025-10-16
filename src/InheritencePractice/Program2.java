package InheritencePractice;
//Multilevel Inheritance Program in Java
public class Program2 {
    public static void main(String[] args) {
        z z = new z();
        z.methodx();
        z.methody();
        z.methodz();
    }
}

class x{

    public void methodx()
    {
        System.out.println("Class X method");
    }

}

class y extends x
{
    public void methody()
    {
        System.out.println("Class Y method");
    }
}

class z extends y{
    public void methodz()
    {
        System.out.println("Class Z method");
    }
}
