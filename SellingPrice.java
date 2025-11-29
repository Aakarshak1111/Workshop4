import java.util.Scanner;

/**
 * Write a description of class SellingPrice here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SellingPrice
{
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       
       float mp;
       char category;
       float discount = 0,sp;
       
       System.out.println("Enter the marked price: ");
       mp = sc.nextFloat();
       
       System.out.println("Enter the category(A/B/C): ");
       category = sc.next().charAt(0);
       
       if (category == 'A' || category == 'a') {
            discount = 0.60f;   // 60% discount
        } 
        else if (category == 'B' || category == 'b') {
            discount = 0.40f;   // 40% discount
        } 
        else if (category == 'C' || category == 'c') {
            discount = 0.20f;   // 20% discount
        }
        else if (category == 'D' || category == 'd') {
            discount = 0.10f;   // 10% discount
        } 
        else {
            System.out.println("Invalid category! No discount applied.");
            discount = 0;
        }
        sp = mp - (mp * discount);
        System.out.println("Selling price= " + sp);
   }
}