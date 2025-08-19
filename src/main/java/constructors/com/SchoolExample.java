package constructors.com;

public class SchoolExample {
    public static void main(String[] args) {
        Student s=new Student("raju",9,3);
        s.display();
        Student s1=new Student("ramu",9,3);
        s1.display();

    }
}

class Student
{
    public String name;
    public int age;
    public int std;


    public Student(String name,int age,int std)
    {
        this.name=name;
        this.age=age;
        this.std=std;
    }
    public void display()
    {
        System.out.println("Student name :"+name+", "+"Student age :"+age+", "+"Student class :"+std);
    }
}
