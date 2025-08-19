package inheritance.com;

public class MultiLelvelInheritance {
    public static void main(String[] args) {

        C c=new C();
        int a=c.add(2,2);
        int b=c.sub(3,2);
        int d=c.mul(20,2);
        System.out.println("Add :"+a);
        System.out.println("Sub :"+b);
        System.out.println("mul :"+d);

    }
}

class A
{
    public int add(int a,int b)
    {
        return a+b;
    }

}
class B extends A
{
    public int sub(int a,int b)
    {
        return a-b;

    }
}
class C extends B
{
    public int mul(int a,int b)
    {
        return a*b;

    }
}
