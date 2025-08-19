package encapsulation.com;

public class EmployeeData {
    public static void main(String[] args) {
        Employee e=new Employee("Raju",100,40);
        System.out.println(e.getEname()+", "+e.getEid() +", "+e.getAge());
        e.setEname("raju sing");
        e.setEid(101);
        e.setAge(41);
        System.out.println("After the setters");

        System.out.println(e.getEname()+", "+e.getEid() +", "+e.getAge());


    }
}

class Employee
{
    private String ename;
    private int eid;
    private int age;

    public Employee(String ename, int eid, int age)
    {
        this.ename = ename;
        this.eid = eid;
        this.age = age;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
