package Interface;

public class Mysite {
    public static void main(String[] args) {
        B b=new B();
        System.out.println(I.age);
        System.out.println(I.location);
        b.show();
        b.config();

    }
}

interface I
{
    int age=20;
    String location="bengaluru";

    void show();
    void config();
}

class B implements I
{
    public void show()
{
    System.out.println("it is show ");
}
public void config()
{
    System.out.println("it is config ");
}

}
