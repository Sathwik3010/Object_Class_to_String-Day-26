package com.codegnan.objectClass;

public class Person {
	int id;
	String name;
	int age;
	
	
	public Person(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}

//	public String toString() {
//		return id+", "+name+", "+age;
//	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p1 = new Person(1, "Dev", 23);
		System.out.println(p1.toString());
		
		Person p2 = new Person(1, "Dev", 23);
		System.out.println(p2);

		Person p3 = new Person(1, "Dev", 23);
		System.out.println(p3);
	}

	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", age=" + age + "]";
	}

}
