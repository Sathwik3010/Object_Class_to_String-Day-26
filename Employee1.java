package com.codegnan.objectClass;

import java.util.Objects;
import java.util.Scanner;

public class Employee1 {

	private int empId;
	private String department;
	
	
	public Employee1(int empId, String department) {
		super();
		this.empId = empId;
		this.department = department;
	}

	@Override
	public boolean equals(Object obj) {
		if(this == obj)
			return true;
		if(obj == null || getClass() != obj.getClass())
			return false;
		
		Employee1 other = (Employee1) obj;
		
		return empId == other.empId && Objects.equals(department, other.department);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int id1 = sc.nextInt();
		String dept1 = sc.next();
		int id2 = sc.nextInt();
		String dept2 = sc.next();
		
		Employee1 e1 = new Employee1(id1, dept1);
		Employee1 e2 = new Employee1(id2, dept2);

		if(e1.equals(e2)) {
			System.out.println("TRUE");
		} else {
			System.out.println("FALSE");
		}
		sc.close();
	}

}
