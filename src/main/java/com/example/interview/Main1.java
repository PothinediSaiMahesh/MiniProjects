package com.example.interview;

import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Main1 {

	public static void main(String[] args) {
		
		Calculator1  cal = new Calculator1();
		BiFunction<Integer,Integer,Integer> f = Calculator1::add;
		System.out.println(f.apply(10, 70));
		
		BiFunction<Integer,Integer,Integer> f1 = Calculator1::multiply;
		System.out.println(f1.apply(10, 20));
		
		Message  m = new Message();
		Consumer<String> c = m::print;
		c.accept("Hello This is Message");
		
		Supplier<Message> msg = Message::new;
		Message m1= msg.get();
		System.out.println(m1);
		
		
		
		
	}

	

}
