package polymorphism.com;

public class MethodOverriding {
    public static void main(String[] args) {

        Child c1=new Child();
        int z=c1.m1(20);
        System.out.println("this is child class method :"+z);

    }
}

class Parent
{
    public int m1(int x)
    {
        return x;
    }

}
class Child extends Parent
{
    public int m1(int y)
    {
        int num=super.m1(10);
        System.out.println("this is parent class method : "+num);
        return y;
    }

}
