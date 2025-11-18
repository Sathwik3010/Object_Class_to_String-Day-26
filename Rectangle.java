package com.codegnan.objectClass;

import java.util.Objects;
import java.util.Scanner;

public class Rectangle {

	double length;
	double width;
	
	
	public Rectangle(double length, double width) {
		super();
		this.length = length;
		this.width = width;
	}




	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Rectangle other = (Rectangle) obj;
		return Double.doubleToLongBits(length) == Double.doubleToLongBits(other.length)
				&& Double.doubleToLongBits(width) == Double.doubleToLongBits(other.width);
	}




	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		double length1 = sc.nextDouble();
		double width1 = sc.nextDouble();
		
		double length2 = sc.nextDouble();
		double width2 = sc.nextDouble();
		
		Rectangle r1 = new Rectangle(length1, width1);
		Rectangle r2 = new Rectangle(length2, width2);

		if(r1.equals(r2)) {
			System.out.println("TRUE");
		} else {
			System.out.println("FALSE");
		}
		sc.close();
	}

}
