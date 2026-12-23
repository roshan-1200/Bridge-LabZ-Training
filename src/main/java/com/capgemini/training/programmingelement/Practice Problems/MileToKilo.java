package com.capgemini.training.programmingelement;

/**
 * Calculates the distance in miles from kilometers.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.*;
public class MileToKilo{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Kilometer = ");
		int k = sc.nextInt();
		System.out.print("Miles = " + (k * 0.621371));
	}
}