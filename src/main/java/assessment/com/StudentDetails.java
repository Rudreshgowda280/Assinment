package assessment.com;

public class StudentDetails {
    public static void main(String[] args) {
        Student s=new Student("raju",101,80);
        s.display();
        Student s1=new Student("ravi",102,83);
                s1.display();

    }
}
class Student
{
    public String Student_name;
    public int roll_no;
    public int marks;

    public Student(String Student_name,int roll_no,int marks)
    {
        this.Student_name=Student_name;
        this.roll_no=roll_no;
        this.marks=marks;
    }
    public void display()
    {
        System.out.println("Student name :"+Student_name);
        System.out.println("Student roll no :"+roll_no);
        System.out.println("student marks:"+marks);
    }
}