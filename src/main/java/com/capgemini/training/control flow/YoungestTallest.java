/**
 * Finds the youngest and tallest among three friends.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class YoungestTallest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Amar's age: ");
        int amarAge = sc.nextInt();
        System.out.print("Enter Amar's height: ");
        double amarHeight = sc.nextDouble();

        System.out.print("Enter Akbar's age: ");
        int akbarAge = sc.nextInt();
        System.out.print("Enter Akbar's height: ");
        double akbarHeight = sc.nextDouble();

        System.out.print("Enter Anthony's age: ");
        int anthonyAge = sc.nextInt();
        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = sc.nextDouble();

        if(amarAge < akbarAge && amarAge < anthonyAge){
            System.out.println("Amar is the youngest");
        }
        else if(akbarAge < amarAge && akbarAge < anthonyAge){
            System.out.println("Akbar is the youngest");
        }
        else if(anthonyAge < amarAge && anthonyAge < akbarAge){
            System.out.println("Anthony is the youngest");
        }
        else{
            System.out.println("There is a tie for the youngest");
        }

        if(amarHeight > akbarHeight && amarHeight > anthonyHeight){
            System.out.print("Amar is the tallest");
        }
        else if(akbarHeight > amarHeight && akbarHeight > anthonyHeight){
            System.out.print("Akbar is the tallest");
        }
        else if(anthonyHeight > amarHeight && anthonyHeight > akbarHeight){
            System.out.print("Anthony is the tallest");
        }
        else{
            System.out.print("There is a tie for the tallest");
        }
    }
}