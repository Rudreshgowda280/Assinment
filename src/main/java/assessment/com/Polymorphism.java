package assessment.com;



public class Polymorphism {
    public static void main(String[] args) {
        Circle  c = new Circle();
        c.draw();
        Square s = new Square();
        s.draw();


    }
}

class Shape
{
   public void draw()
    {
        System.out.println("Drawing a Shape");
    }
}


class Circle extends Shape
{

   public void draw()
    {
        System.out.println("Drawing a Circle");
    }
}


class Square extends Shape
{

   public void draw()
    {
        System.out.println("Drawing a Square");
    }
}

