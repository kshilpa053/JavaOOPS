package InheritencePractice;

public class Program5 {
    public static void main(String[] args) {
        Rectangle Rc = new Rectangle( 5,6  );
        double Area = Rc.getArea();
        System.out.println("Area of Rectangle is " + Area );
    }

}

class Shape{
    public double getArea(){
        System.out.println("Area");
        return 0;
    }
}
class Rectangle extends Shape{

    double Length;
    double width;

    public Rectangle(double Length, double width){
        this.Length = Length;
        this.width = width;
    }

    public double getArea(){
        return Length * width;
    }
}