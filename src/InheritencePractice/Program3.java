package InheritencePractice;

public class Program3 {
    public static void main(String[] args) {
        Animal A = new Animal();
        Cat cat = new Cat();
        A.makeSound();
        cat.makeSound();
    }

}

class Animal{
    void makeSound(){
        System.out.println("Animal sound");
    }
}
class Cat extends Animal{
    @Override
    void makeSound(){
        System.out.println("Cat is Bark");
    }
}