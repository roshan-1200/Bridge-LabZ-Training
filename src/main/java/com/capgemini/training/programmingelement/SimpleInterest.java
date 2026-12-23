package com.capgemini.training.programmingelement;

/**
 * Calculates the simple interest.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;
public class SimpleInterest{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Principal = ");
		int p = sc.nextInt();
		System.out.print("Rate = ");
		int r = sc.nextInt();
		System.out.print("Time = ");
		int t = sc.nextInt();
		System.out.print("Simple Interest = " + ((p * r * t) / 100));
	}
}
	