public class Module22_Tasks {

    public static void main(String[] args) {
        AnimalBox<Cat> catBox = new AnimalBox<>(new Cat("Мурка"));
        AnimalBox<Dog> dogBox = new AnimalBox<>(new Dog("Бобик"));

        Cat cat = catBox.getAnimal();
        Dog dog = dogBox.getAnimal();

        System.out.println(cat.getType());
        cat.eat();
        cat.makeSound();
        cat.play();

        System.out.println(dog.getType());
        dog.eat();
        dog.makeSound();
        dog.play();
    }
}

enum AnimalType {
    CAT,
    DOG
}

abstract class Animal {
    protected String name;
    private AnimalType type;

    public Animal(String name, AnimalType type) {
        this.name = name;
        this.type = type;
    }

    public AnimalType getType() {
        return type;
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
        super(name, AnimalType.CAT);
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
        super(name, AnimalType.DOG);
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

class AnimalBox<T extends Animal> {
    private T animal;

    public AnimalBox(T animal) {
        this.animal = animal;
    }

    public T getAnimal() {
        return animal;
    }
}
