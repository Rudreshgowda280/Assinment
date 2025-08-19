package assessment.com;

import java.util.Scanner;

public class PositiveNegetiveNumber {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the one number :");
        int num=sc.nextInt();

        if(num > 0)
        {
            System.out.println(num+" Positive number");
        }
        else
        {
            System.out.println(num+" negative number");
        }
    }
}
