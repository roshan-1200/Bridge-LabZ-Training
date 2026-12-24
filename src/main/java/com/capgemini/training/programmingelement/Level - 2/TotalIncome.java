/**
 * Computes the Total Income of a person.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;
public class TotalIncome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("salary: ");
        double salary = sc.nextDouble();
        System.out.print("bonus: ");
        double bonus = sc.nextDouble();
        double income = salary + bonus;
        System.out.print("The salary is INR " + salary + " and bonus is INR " + bonus + ". Hence Total Income is INR " + income);
    }
}