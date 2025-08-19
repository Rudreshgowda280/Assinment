package inheritance.com;

public class SinglevelInheritance {
    public static void main(String[] args) {

        child c=new child();
        c.m1();
        c.m2();

    }
}

class Parent
{
    public void m1()
    {
        System.out.println("this is parent class m1 method");

    }

}
class child extends Parent
{
    public void m2()
    {
        System.out.println("this is child class m2 method ");
    }
}
