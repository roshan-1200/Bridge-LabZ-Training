package com.capgemini.training.programmingelement;

/**
 * Calculates the volume of cylinders.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;
public class VolumeCylinder {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Radius = ");
		int r = sc.nextInt();
		System.out.print("Height = ");
		int h = sc.nextInt();
		float pie = 3.14f;
        System.out.println("Volume of Cylinder = " + ( pie * (r*r) * h));
    }
}