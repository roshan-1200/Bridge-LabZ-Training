package com.capgemini.training.programmingelement;

/**
 * Calculates the perimeter of rectangle.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.*;
public class PerimeterRectangle{
	public static void main (String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Length = ");
		int l = sc.nextInt();
		System.out.print("Width = ");
		int w = sc.nextInt();
		System.out.print(2 * (l + w));
	}
}
