package com.ak.collection.list;

public class WrapperClass {

	public static void main(String[] args) {
		
		int n = 20;
		
		//converting int into Integer wrap class is known as auto boxing;
		
		Integer n3 = n;
		
		//Converting wrapper class into int is known as auto unboxing
		
		int n4 = n3;
		
		//Integer is a wrapper class of int
		Integer n2 = 30;
		
		String str = "1234";
		
		Integer parse = Integer.parseInt(str);
		System.out.println(parse);
		
	}

}
