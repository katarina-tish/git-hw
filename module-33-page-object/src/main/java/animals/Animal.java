package animals;

enum AnimalType {
    CAT,
    DOG
}

abstract class Animal {
    protected final String name;
    private final AnimalType type;

    public Animal(String name, AnimalType type) {
        this.name = name;
        this.type = type;
    }

    public AnimalType getType() {
        return type;
    }

    public String eat() {
        return name + " ест";
    }

    public abstract String makeSound();
}

interface Pet {
    String play();
}

class Cat extends Animal implements Pet {
    public Cat(String name) {
        super(name, AnimalType.CAT);
    }

    @Override
    public String makeSound() {
        return name + " мяукает";
    }

    @Override
    public String play() {
        return name + " играет с клубком";
    }
}

class Dog extends Animal implements Pet {
    public Dog(String name) {
        super(name, AnimalType.DOG);
    }

    @Override
    public String makeSound() {
        return name + " лает";
    }

    @Override
    public String play() {
        return name + " играет с мячом";
    }
}

class AnimalBox<T extends Animal> {
    private final T animal;

    public AnimalBox(T animal) {
        this.animal = animal;
    }

    public T getAnimal() {
        return animal;
    }
}
