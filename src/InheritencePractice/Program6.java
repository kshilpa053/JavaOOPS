package InheritencePractice;

public class Program6 {
    public static void main(String[] args) {
        HRManager HM = new HRManager();
        HM.addEmployee();
        HM.work();
        HM.getSalary();
    }

}

class Employee {
    void work() {
        System.out.println("Employee Work");
    }

    void getSalary() {
        System.out.println("Employee Salary");
    }
}

class HRManager extends Employee{
    void addEmployee(){
        System.out.println("New Employee");
    }
}