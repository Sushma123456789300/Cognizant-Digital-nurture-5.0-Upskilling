class Animal {

    // Method in parent class
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class inherits Animal
class Dog extends Animal {

    // Overriding parent method
    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}

public class InheritanceExample {
    public static void main(String[] args) {

        // Parent class object
        Animal animal = new Animal();
        animal.makeSound();

        // Child class object
        Dog dog = new Dog();
        dog.makeSound();
    }
}