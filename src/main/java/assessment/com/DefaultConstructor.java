package assessment.com;

public class DefaultConstructor {
    public static void main(String[] args) {

        Car c=new Car();

    }
}
class Car
{
    public Car()
    {
        System.out.println("Car object is created");
    }
}