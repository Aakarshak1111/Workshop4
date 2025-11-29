import java.util.Scanner;

/**
 * Write a description of class SellingPriceSwitch here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SellingPriceSwitch
{
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        float mp;
        char category; 
        float discount = 0, sp;

        System.out.print("Enter the marked price: ");
        mp = sc.nextFloat();

        System.out.print("Enter category (A/B/C/D): ");
        category = sc.next().charAt(0);
        
         switch (Character.toUpperCase(category)) {
            case 'A':
                discount = 0.60f;   // 60% discount
                break;
            case 'B':
                discount = 0.40f;   // 40% discount
                break;
            case 'C':
                discount = 0.20f;   // 20% discount
                break;
            case 'D':
                discount = 0.10f;   // 10% discount
                break;
            default:
                System.out.println("Invalid category! No discount applied.");
                discount = 0;
        }

        sp = mp - (mp * discount);

        System.out.println("Selling Price = " + sp);
    }
}

