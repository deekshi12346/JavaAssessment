
import java.util.Scanner;

public class problem1 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter 1st number : ");//give an input 
        double a = sc.nextDouble();
         System.out.print("Enter 2nd number : ");//give 2nd input
            double b = sc.nextDouble();

        System.out.print("Enter any operation to perform (+,-,*,/)");//specifying operations to perform
           char oper = sc.next().charAt(0); //here Ive taken the 1st character operator for Ex if user enters + then + will be taken as 1st operator  
                  double res= 0;
        if (oper=='+')
            res=a+b;
          else if (oper=='-')
            res=a-b;
        else if (oper=='*')
            res=a*b;
           else if (oper=='/')
        	 if (b!=0) {
                 res=a / b;
        	 }
             else {
                 System.out.println("Number cannot be  by 0");//if b value is 0 then the console will show this msg 
             }
        else {
                System.out.println("Invalid case please enter proper number");
        }
             System.out.println("Answer is= "+res);
    }
}
