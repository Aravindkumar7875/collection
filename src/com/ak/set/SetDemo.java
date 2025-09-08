package com.ak.set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class SetDemo {

	//Set allocates default 16 size space
	//It is load factor - when the last node is about to fill at 0.75% It fills the next node
	public static void main(String[] args) {

		//Hash Set does not maintains Insertion Order
		//Hash Set does  not allows duplicates
		//Set is used in bank application for example, next account number should not be known
		
		HashSet<Integer> hashSet = new HashSet<Integer>();
		hashSet.add(100);
		hashSet.add(200);
		hashSet.add(300);
		hashSet.add(400);
		
		System.out.println(hashSet);
		
	
		
		
		
		//Linked Hash Set maintains Insertion Order
		//Does not allows duplicates
		//It acts as node similar to linked list
		LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
		linkedHashSet.add(10);
		linkedHashSet.add(20);
		linkedHashSet.add(30);
		linkedHashSet.add(40);

	}

}
