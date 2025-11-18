package com.codegnan.objectClass;

import java.util.Objects;
import java.util.Scanner;

public class Student {
	
	int id;
	String name;
	
	
	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	
	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return id == other.id && Objects.equals(name, other.name);
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int id1 = sc.nextInt();
		sc.nextLine();
		String name1 = sc.next();
		
		int id2 = sc.nextInt();
		sc.nextLine();
		String name2 = sc.next();
		
		Student s1 = new Student(id1, name1);
		Student s2 = new Student(id2, name2);
		
		if(s1.equals(s2)) {
			System.out.println("TRUE");
		} else {
			System.out.println("FALSE");
		}
		sc.close();
	}

}
