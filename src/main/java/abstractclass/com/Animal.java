package abstractclass.com;

public class Animal {
    public static void main(String[] args) {
        Dog1 d=new Dog1();
        d.eat();
        d.make_sound();
        Cat c=new Cat();
        c.make_sound();
        Cow c1=new Cow();
        c1.make_sound();


    }
}
abstract class Animal1
{
    public void eat()
    {
        System.out.println("animals are eat by mouth");
    }
    public abstract void make_sound();
}

class Dog1 extends Animal1
        {
            public void make_sound()
            {
                System.out.println("dog make a sound barks");
            }
        }

class Cat extends Animal1
{
    public void make_sound()
    {
        System.out.println("cat make a sound meows");
    }
}


class Cow extends Animal1
{
    public void make_sound()
    {
        System.out.println("cow make a sound moo");
    }

}


