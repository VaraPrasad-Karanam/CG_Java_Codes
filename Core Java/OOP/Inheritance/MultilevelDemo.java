package OOP.Inheritance;

class Animal {
    void eat() {
        System.out.println("Eating...");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Barking...");
    }
}

class Puppy extends Dog {
    void run() {
        System.out.println("Running...");
    }
}

public class MultilevelDemo {
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();  
        p.bark(); 
        p.run(); 
    }
}
