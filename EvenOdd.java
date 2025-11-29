import java.util.Scanner;

/**
 * Write a description of class EvenOdd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class EvenOdd
{
   public static void main(String[] args){
       int num;
       
       System.out.println("Enter the number");
       Scanner sc = new Scanner(System.in);
       num = sc.nextInt();
       if (num % 2 == 0){
           System.out.println("the number is even");
       }else{
           System.out.println("the numbeer is false");
       }
   }
}