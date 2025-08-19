package inheritance.com;

import javax.xml.catalog.Catalog;

public class hierachicalInheritance {
    public static void main(String[] args) {
        System.out.println("Animal parent class and Dog child class");
        Dog d=new Dog();
        d.eat();
        d.bark();

        System.out.println("Animal parent class and Cat child class");
        Cat c=new Cat();
        c.eat();
        c.meow();


    }
}
class Animal
{
    public void eat()
    {
        System.out.println("Eating");
    }
}

class Dog extends Animal
{
    public void bark()
    {
        System.out.println("Dog eat Barking");
    }
}

class Cat extends Animal
{
    public void meow()
    {
        System.out.println("Cat eat Meowing");
    }
}
