package constructors.com;

public class ConstructorCarExample {
    public static void main(String[] args) {
        Car c=new Car("suzuki","Red",2020);
        c.display();
        Car c1=new Car("vagenar","white",2024);
        c1.display();



    }
}
class Car
{
    public String carname;
    public String carcolur;
    public int carpassing;

    public Car(String carname,String carcolur,int carpassing)
    {
        this.carname=carname;
        this.carcolur=carname;
        this.carpassing=carpassing;
    }

    public void display()
    {
        System.out.println("carname :"+carname+", "+"carcolur :"+carcolur+", "+"carpassing :"+carpassing);
    }
}