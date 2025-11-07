package ABSTRACTINTERFACE;

public interface Animal {

    void makeSound();
    void eat();

}

class Dog implements Animal{


    @Override
    public void makeSound() {
        System.out.println("Dog barks");

    }

    @Override
    public void eat() {
        System.out.println("milk-bread");
    }

    public void main(String[] args) {
        Animal d=new Dog();
    }
}
