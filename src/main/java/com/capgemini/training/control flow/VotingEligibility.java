/**
 * Checks whether a person is eligible to vote.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class VotingEligibility{
    public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        if(age >= 18){
            System.out.print("The person's age is " + age + " and can vote.");
        }
        else{
           System.out.print("The p*rson's age is " + age + " and cann't vote.");
        }
    }
}