import java.util.Scanner;

/**
 * Write a description of class DivisibleCheckNested here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DivisibleCheckNested
{
    public static void main(String[] args){
          Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 3 == 0) {  
            if (num % 5 == 0) {
                System.out.println(num + " is divisible by both 3 and 5");
            } else {
                System.out.println(num + " is divisible by 3 but not by 5");
            }
        } else {
            System.out.println(num + " is not divisible by both 3 and 5");
        }
    }
}