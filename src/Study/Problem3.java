import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number here- ");
        int a = sc.nextInt();
        
if (a%2==0){
            a=a-1;//if no is even previous odd number will be taken
        }
              for(int i=1; i<=a*2-1; i+=2) {//initially the loop starts with 1st odd number
            System.out.print(i);    //Printing odd numbers till 2*a - 1 condition becomes false ex : if a=5 5*2-1=9 so it will priny 5 digits 

            if (i<a*2 -1){ //increases i by 2 in each iterations so this ensures the difference of odd numbers
     System.out.print(", ");
            }
        }

    }
}
