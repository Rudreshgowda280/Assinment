package assessment.com;

import java.util.Scanner;

public class Average3Number {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 3 numbers :");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        int result=((a+b+c)/3);
        System.out.println("Average of 3 numbers :"+ result);

        sc.close();
    }
}
