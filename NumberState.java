import java.util.Scanner;

/**
 * Write a description of class NumberState here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NumberState
{
   public static void main(String[] args){
       int num;
       
       System.out.println("Enter the number");
       Scanner sc = new Scanner(System.in);
       num = sc.nextInt();
       if (num >0 ){
           System.out.println("the number is positive");
       }else if(num == 0){
           System.out.println("the number is zero");
       
        }else{
           System.out.println("the number is negative");
       }
   }
}