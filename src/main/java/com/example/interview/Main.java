package com.example.interview;

public class Main {
	
	public static void main(String[] args) {
		
		Calculator cal = (a,b) -> a+b;
		{
		System.out.println(cal.add(10, 20));
        System.out.println(cal.add(30, 50));
        System.out.println(cal.add(80, 90));
	}
	}
}




@FunctionalInterface
interface Calculator{
	
	int add(int a,int b);
	
	
}