package com.capgemini.training.programmingelement;
/**
 * Calculates the area of circle.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */ 

import java.util.Scanner;
public class AreaCircle {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Radius = ");
		int r = sc.nextInt();
		float pi = 3.14f;
        System.out.println("Area of Circle = " + (pi * (r * r)));
    }
}