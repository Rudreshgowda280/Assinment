package assessment.com;

import java.util.Scanner;

public class SumOfEvenOddNumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int osum=0,esum=0;
        int num;
        System.out.println("Enter any 5 numbers :");
        for (int i=1;i<=5;i++)
        {
            num = sc.nextInt();
            if(num % 2 == 0)
            {
                esum += num;
            }
            else
            {
                osum += num;
            }
        }


        System.out.println("sum of odd sum :"+ osum);
        System.out.println("sum if even sum :"+ esum);

    }
}
