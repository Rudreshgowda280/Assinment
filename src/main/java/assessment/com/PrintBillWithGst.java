package assessment.com;

import java.util.Scanner;

public class PrintBillWithGst {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("enter pencil rate :");
        float pencil=sc.nextFloat();
        System.out.println("enter pen rate :");
        float pen=sc.nextFloat();
        System.out.println("enter eraser rate :");
        float eraser=sc.nextFloat();

        float total= pencil+pen+eraser;
        System.out.println("total bill without GST :"+total);

        float gst= total*0.18f;

        System.out.println("GST 18% :"+gst);

        float total_bill= total+gst;
        System.out.println("total bill with gst :"+ total_bill);


        sc.close();



    }
}
