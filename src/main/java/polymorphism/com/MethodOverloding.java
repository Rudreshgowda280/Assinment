package polymorphism.com;

public class MethodOverloding {
    public static void main(String[] args) {
        Employee e= new Employee(101);
        Employee e1= new Employee("rudresh",26);
        Employee e2= new Employee(36000,"bengaluru");
        System.out.println("Employee id :"+e.empid);
        System.out.println("Employee name :"+e1.empname+", "+"Employee age :"+e1.empage);
        System.out.println("Employee salary :"+e2.empsal+", "+"Employee location :"+e2.emplocation);


    }
}

class Employee
{
    public int empid;
    public Employee(int empid)
    {
        this.empid=empid;
    }

    public String empname;
    public int empage;

    public Employee(String empname,int empage)
    {
        this.empname=empname;
        this.empage=empage;
    }

    public int empsal;
    public String emplocation;

    public Employee(int empsal,String emplocation)
    {
        this.empsal=empsal;
        this.emplocation=emplocation;
    }

}
