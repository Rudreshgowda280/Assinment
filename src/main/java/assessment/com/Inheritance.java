package assessment.com;

public class Inheritance {
    public static void main(String[] args) {
        Dog d=new Dog();
        d.make_sound();
        d.dog_sound();


    }
}
class Animal
{
    public void make_sound()
    {
        System.out.println("animal make sound");
    }
}
class Dog extends Animal
{
    public void dog_sound()
    {
        System.out.println("dog sound barks");
    }
}


