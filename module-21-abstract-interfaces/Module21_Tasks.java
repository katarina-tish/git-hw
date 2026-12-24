public class Module21_Tasks {

    public static void main(String[] args) {
        Cat cat = new Cat("Мурка");
        Dog dog = new Dog("Бобик");

        cat.eat();
        cat.makeSound();
        cat.play();

        dog.eat();
        dog.makeSound();
        dog.play();
    }
}

abstract class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + " ест");
    }

    public abstract void makeSound();
}

interface Pet {
    void play();
}

class Cat extends Animal implements Pet {

    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " мяукает");
    }

    @Override
    public void play() {
        System.out.println(name + " играет с клубком");
    }
}

class Dog extends Animal implements Pet {

    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " лает");
    }

    @Override
    public void play() {
        System.out.println(name + " играет с мячом");
    }
}
