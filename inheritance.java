

//Single Inheritance-------------------------------------------------------------------------
class Dog{
  void display(){
    System.out.println("Dog sounds like Bow! Bow!");
  }
}
class Cat extends Dog{
  void meow(){
    System.out.println("Cat sounds like Meow! Meow!");
  }
} 

//Multilevel Inheritance---------------------------------------------------------------------
class Grandfather{
  int age1 = 92;
  void gf(String name){
    System.out.println("My Grandfather's name is "+name+" and he is " + age1 + " years old");
  }
}
class Father extends Grandfather{
  int age2 = 62;
  void father(String name){
    System.out.println("My Father's name is " + name + " and he is " + age2 + " years old");
  }
}
class Son extends Father{
  int age3 = 30;
  void son(String name){
    System.out.println("My name is " + name + " and I am " + age3 + "years old");
  }
}

//Hierarchial Inheritance---------------------------------------------------------------------
class Vehicle{
  void run(){
    System.out.println("All vehicles are run by Engines");
  }
}
class Car extends Vehicle{
  void start(){
    System.out.println("All cars run on 4 wheels!");
  }
}
class Bike extends Vehicle{
  void clutch(){
    System.out.println("All Bikes run on 2 wheels!");
  }
}

//Multiple Inheritance---------------------------------------------------------------------
interface A{
  default void apple(){
    System.out.println("A stands for Apple");
  }
}
interface B{
  default void ball(){
    System.out.println("B stands for Ball");
  }
}
class C implements A,B{
  public void cat(){
    A.super.apple();
    B.super.ball();
  }
}

//Method Overriding------------------------------------------------------------------------
class Teacher{
  public void makesound(){
    System.out.println("Teacher is making sound");
  }
}
class students extends Teacher{
  @Override
  public void makesound(){
    System.out.println("Now Students are making sound");
  }
}

public class inheritance{
  public static void main(String[] args) {

      //Single Inheritance
      Cat animal = new Cat();
      System.out.println("Example for Single Inheritance");
      animal.meow();
      animal.display();
      System.out.println("-------------------------");

      //Multilevel Inheritance
      Son obj = new Son();
      System.out.println("Example for Multilevel inheritance");
      obj.gf("Kaveri Goundar");
      obj.father("Murugan");
      obj.son("Vikram");
      System.out.println("-------------------------");

      //Hierarchial Inheritance
      Car engine = new Car();
      System.out.println("Example for Hierarchial inheritance");
      engine.run();
      engine.start();
      Bike acclerator = new Bike();
      acclerator.run();
      acclerator.clutch();
      System.out.println("-------------------------");

      //Multiple Inheritance
      C comic = new C();
      System.out.println("Example for Multiple inheritance");
      comic.apple();
      comic.ball();
      System.out.println("-------------------------");

      //Method Overriding
      Teacher staff = new Teacher();
      Teacher Child = new students();
      System.out.println("Example for Method Overriding");
      staff.makesound();
      Child.makesound();
      System.out.println("-------------------------");

  }
}