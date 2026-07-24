// Interface
interface Sports {
    void playSport();
}
// Abstract Class
abstract class Person {
    String name;
    // Constructor
    Person(String name) {
        this.name = name;
    }
    // Abstract Method
    abstract void displayRole();
    // Normal Method
    void showName() {
        System.out.println("Name: " + name);
    }
}
// Parent Class (Inheritance)
class Employee extends Person implements Sports {
    int id;
    // Constructor
    Employee(String name, int id) {
        super(name);
        this.id = id;
    }
    // Method Overriding
    @Override
    void displayRole() {
        System.out.println("Role: Employee");
    }
    // Interface Method
    @Override
    public void playSport() {
        System.out.println(name + " plays Cricket.");
    }
    // Method Overloading
    void work() {
        System.out.println(name + " is working.");
    }
    void work(int hours) {
        System.out.println(name + " worked for " + hours + " hours.");
    }
}
// Child Class (Inheritance)
class Manager extends Employee {
    // Constructor
    Manager(String name, int id) {
        super(name, id);
    }
    // Method Overriding
    @Override
    void displayRole() {
        System.out.println("Role: Manager");
    }
}
public class OOPDemo {
    public static void main(String[] args) {
        // Class and Object
        Employee e1 = new Employee("Nikita", 101);
        System.out.println("----- Employee Details -----");
        e1.showName();
        System.out.println("ID: " + e1.id);
        // Method Overloading
        e1.work();
        e1.work(8);
        // Abstract Class Method
        e1.displayRole();
        // Interface Method
        e1.playSport();
        System.out.println();
        // Inheritance and Method Overriding
        Manager m1 = new Manager("Rahul", 201);
        System.out.println("----- Manager Details -----");
        m1.showName();
        System.out.println("ID: " + m1.id);
        m1.displayRole();
        m1.playSport();
    }
}
