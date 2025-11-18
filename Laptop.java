package com.codegnan.objectClass;

import java.util.Scanner;

public class Laptop {
	String brand;
	int ram;
	
	public Laptop(String brand, int ram) {
		super();
		this.brand = brand;
		this.ram = ram;
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String brand = sc.next();
		int ram = sc.nextInt();
		Laptop l = new Laptop(brand, ram);
		System.out.println(l.toString());
		sc.close();
	}

	@Override
	public String toString() {
		return "Laptop [brand=" + brand + ", ram=" + ram + "]";
	}

}
