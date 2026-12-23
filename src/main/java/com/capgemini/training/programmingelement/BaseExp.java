package com.capgemini.training.programmingelement;

/**
 * Calculates the exponentiation.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.*;
public class BaseExp{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Base = ");
		int b = sc.nextInt();
		System.out.print("Exponent = ");
		int e = sc.nextInt();
		System.out.print("Base raised to exponenet = " + (Math.pow(b, e)));
	}
}