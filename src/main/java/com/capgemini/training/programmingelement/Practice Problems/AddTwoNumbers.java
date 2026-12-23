package com.capgemini.training.programmingelement;

/**
 * Calculates the sum of two numbers.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */ 
 
import java.util.Scanner;

public class AddTwoNumbers {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("a = ");
		int a = sc.nextInt();
		System.out.print("b = ");
		int b = sc.nextInt();
        System.out.println("Sum = " + (a+b));
    }
}