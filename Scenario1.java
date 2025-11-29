import java.util.Scanner;

/**
 * Write a description of class Scenario1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Scenario1
{
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       
       System.out.println("Enter the annual inclome (NPR): ");
       double income = sc.nextDouble();
       
       double tax = 0;
       
       if (income <= 500000){
           tax = income * 0.01; // 1% tax is taken
       }
       else if(income <= 700000){
           tax = (500000 * 0.01)+((income - 500000) * 0.10);//10% tax is taken from remaning two lakh
       }
       else if(income <= 1200000){
           tax = (500000 * 0.01) + (200000 * 0.10) +((income - 700000) * 0.20); //1% for 5lakh 10% for 2 lakh and 20% for remaning 5 lakh
       }
       else{
           tax = (500000 * 0.01) + (200000 * 0.10) + (500000 * 0.20) + ((income - 1200000) * 0.30); //Extra slab goes for 30% 
       }
       
       System.out.println("The total tax payable is (NPR): " + tax);
   }
}