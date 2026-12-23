package com.capgemini.training.programmingelement;

/**
 * Calculates the temperature in both Celsius and Fahrenheit.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.*;
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Celsius = ");
		int c = sc.nextInt();
        System.out.println("Fahrenheit = " + ((c * 9)/5 + 32));
    }
}