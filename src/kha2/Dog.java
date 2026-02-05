package kha2;

public class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog is making sound");
    }

    public void bark(){
        System.out.println("Dog is barking");
    }
}
