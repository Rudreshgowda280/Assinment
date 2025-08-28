package Interface;

public class DoubleInterface {
    public static void main(String[] args) {
        Pig p=new Pig();
        p.sleep();
        p.make_sound();

    }
}

interface Ani
{
    void sleep();
}
interface Mal
{
    void make_sound();
}

class Pig implements Ani,Mal
{

    public void sleep() {
        System.out.println("animals sleeping closing ice");
    }

    public void make_sound() {
        System.out.println("pig make sound mee mee");
    }
}
