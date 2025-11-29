import java.util.Scanner;

/**
 * Write a description of class ResultCheck here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ResultCheck
{
    public static void main(String[] args){
        long passMark = 40;
        long fullMark = 100;
        long result;
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the result mark");
        result = sc.nextLong();
        
        if(result>=passMark){
            System.out.println("You have pass the exam");
        }else{
            System.out.println("You have fail the exam");
        }
        
    }
}