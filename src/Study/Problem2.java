
import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
    	System.out.println("Enter Number");
        Scanner s= new Scanner(System.in);
        int a=s.nextInt();//Input to console
           for (int i=1;i<=a;i++){//Ive taken for loop to iterate each number , and For loop ends when condition i<=a fails
              System.out.print(2*i-1);// this is the logic Ive applied to get even numbers Suppose if a is 2 then the 2 numbers are 2*1-1=1 , in 2nd iteration i becomes 2, then 2*2-1=3
              
              if (i<a)//it will print until the condition fails
       System.out.print(", ");
        }
    }
}
