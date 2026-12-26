package unit3;
public class InheritanceDemo {
    static class Animal {
        void eat() { System.out.println("The animal is eating."); }
    }
    static class Dog extends Animal {
        void bark() {
            System.out.println("The dog is barking.");
        }
    }
    static class Puppy extends Dog {} // Animal -> Dog -> Puppy: multilevel.
    static class Cat extends Animal {} // Dog and Cat share Animal: hierarchical.
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.bark();
        new Puppy().bark();
        new Cat().eat();
    }
}
