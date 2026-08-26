import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Asha", new Address("Delhi"));
        student.setName("Asha Sharma");
        System.out.println(student.introduce());

        Printer printer = new Printer();
        printer.print("Compile-time polymorphism");
        printer.print(42);

        Employee employee = new Developer("Ravi");
        employee.work();
        employee = new Manager("Mira");
        employee.work();

        Payment payment = new CardPayment();
        payment.pay(500);
        new Checkout().checkout(payment, 1200);

        Shape square = new Square(4);
        System.out.println("Area: " + square.area());

        Team team = new Team(List.of(student));
        System.out.println("Team size: " + team.size());

        Car car = new Car();
        car.start();
    }
}

class Student {
    private String name;
    private final Address address;

    Student(String name) {
        this(name, new Address("Unknown"));
    }

    Student(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    String getName() {
        return name;
    }

    void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        this.name = name;
    }

    String introduce() {
        return getName() + " lives in " + address.city();
    }
}

record Address(String city) {}

class Printer {
    void print(String value) {
        System.out.println(value);
    }

    void print(int value) {
        System.out.println(value);
    }
}

abstract class Employee {
    private final String name;

    Employee(String name) {
        this.name = name;
    }

    String name() {
        return name;
    }

    abstract void work();
}

class Developer extends Employee {
    Developer(String name) {
        super(name);
    }

    @Override
    void work() {
        System.out.println(name() + " writes code");
    }
}

class Manager extends Employee {
    Manager(String name) {
        super(name);
    }

    @Override
    void work() {
        System.out.println(name() + " leads the team");
    }
}

interface Payment {
    void pay(int amount);
}

class CardPayment implements Payment {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " by card");
    }
}

class Checkout {
    void checkout(Payment payment, int amount) {
        payment.pay(amount);
    }
}

abstract class Shape {
    abstract double area();
}

class Square extends Shape {
    private final double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }
}

class Team {
    private final List<Student> students = new ArrayList<>();

    Team(List<Student> students) {
        this.students.addAll(students);
    }

    int size() {
        return students.size();
    }
}

class Car {
    private final Engine engine = new Engine();

    void start() {
        engine.start();
    }

    private static class Engine {
        void start() {
            System.out.println("Engine started");
        }
    }
}
