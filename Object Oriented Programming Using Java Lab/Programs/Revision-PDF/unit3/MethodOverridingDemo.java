package unit3;
public class MethodOverridingDemo {
 static class Animal {
  void sound() { System.out.println("Animal makes a sound"); }
 }
 static class Dog extends Animal {
  @Override
  void sound() { System.out.println("Dog barks"); }
 }
 public static void main(String[] args) {
  Animal animal = new Animal();
  Animal dog = new Dog();
  animal.sound();
  dog.sound();
 }
}
