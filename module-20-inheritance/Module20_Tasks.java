public class Module20_Tasks {

    public static void main(String[] args) {
        Cat cat = new Cat("Мурка");
        Dog dog = new Dog("Бобик");

        cat.eat();
        cat.makeSound();

        dog.eat();
        dog.makeSound();
    }
}

class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + " ест");
    }

    public void makeSound() {
        System.out.println("Животное издаёт звук");
    }
}

class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " мяукает");
    }
}

class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " лает");
    }
}
