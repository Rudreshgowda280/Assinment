package Interface;

public class Developer {
    public static void main(String[] args) {
        Computer lap=new Laptop();
        Computer dest=new Destop();

        Devaloper  d= new Devaloper();
        d.devApp(lap);

    }
}

interface Computer
{
    void code();
}

class Laptop implements Computer
{
    public void code()
    {
        System.out.println("code,compailar and run");
    }
}

class Destop implements Computer
{
    public void code()
    {
        System.out.println("code,compailar and run: faster");
    }
}

class Devaloper
{
    public void devApp(Computer lap)
    {
        lap.code();
    }
}

