package polymorphism.com;

public class TestOverLoading {
    public static void main(String[] args) {
        Test t= new Test();
        String s= t.m1(true);
        System.out.println(s);

        Test t1=new Test();
        String s1= t.m1();
        System.out.println(s1);

    }
}
class Test
{
    public String m1(boolean a)
    {
        if(a)
        {
            return "a is True";
        }
        else {
            return "a is False";
        }
    }
    public String m1()
    {
        return "No a provide";
    }


}