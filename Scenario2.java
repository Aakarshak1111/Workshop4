import java.util.Scanner;

/**
 * Write a description of class Scenario2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Scenario2
{
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       
       System.out.println("enter the age group (child/adult/senior): ");
       String ageGroup = sc.nextLine().toLowerCase();
       
       System.out.println("enter the Language (hindi/nepali/english): ");
       String language = sc.nextLine().toLowerCase();
       
       System.out.println("Are you Student?(Yes/No): ");
       String isStudent = sc.nextLine().toLowerCase();
       
       System.out.println("Is today festible?(Yes/No): ");
       String isFestival = sc.nextLine().toLowerCase();
       
       double price;
       
       if (ageGroup.equals("child")){
           price = 150;
       }else if (ageGroup.equals("adult")){
           price = 250;
       }else if (ageGroup.equals("senior")){
           price = 200;
       }else{
           System.out.println("!!! Invalid age group");
           return;
       }
       
       if (language.equals("hindi")){
           price += 50;
       }else if (language.equals("english")){
           price = 200;
       }else if (!language.equals("nepali")){
           System.out.println("!!! Invalid language !!!");
           return;    
       }
       
       // 20% discount
       if(isStudent.equals("yes")){
           price = price * 0.80;
       }
       
       // 15% discount
       if(isFestival.equals("yes")){
           price = price * 0.85;
       }
       
       System.out.println("Final ticket price is: " + price);
   }
}