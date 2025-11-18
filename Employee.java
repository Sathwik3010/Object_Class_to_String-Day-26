package com.codegnan.objectClass;

import java.util.Scanner;

public class Employee {
	
	String name;
	int id;
	
	
	public Employee(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}

	
	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + "]";
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		int id = sc.nextInt();
		
		Employee emp = new Employee(name, id);
		System.out.println(emp.toString());
		sc.close();
	}

}
