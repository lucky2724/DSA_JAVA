package com.day03javabasics02;

public class Subjects {
	int maths;
	int physics;
	int chemistry;

	void getAll() {
		System.out.println("=============================");
		System.out.println("Maths marks     : " + maths);
		System.out.println("Physics marks   : " + physics);
		System.out.println("Chemistry marks : " + chemistry);
		System.out.println("Total marks : " + (maths + physics + chemistry));
	}

	public static void main(String[] args) {
		System.out.println("main method started..");
		Subjects s = new Subjects();
		s.maths = 100;
		s.physics = 100;
		s.chemistry = 100;
		
		s.getAll();
		
		Subjects s1 = new Subjects();
		s1.maths = 98;
		s1.physics = 87;
		s1.chemistry = 95;
		
		s1.getAll();
		

	}
}
