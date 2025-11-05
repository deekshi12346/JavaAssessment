
import java.util.*;

public class Problem4 {
    public static void main(String[] args) {
          int[] arr={1,2,6,9,12,24,34,42,43,55};//Integer Array
        HashMap<Integer,Integer> map=new HashMap<>();// take an Empty hashmap 

        for (int i=1;i<=9;i++){//
               int count=0;//initially set the count of Divisible numbers to 0
            for(int n:arr) {//hv taken enhanced for loop to iterate through each digit in an array
                  if(n%i ==0){//if condition passes count will get incremented Ex 1 can be divied by all number and remainder will be 0 , hence 1 is a divident of all numbers in an array
                	count++ ;
                }
            map.put(i,count);//the elements and count will be store in hashmap reference variable
        }
        } 

        
        System.out.print("The count is"+" "+map);
    }
}
