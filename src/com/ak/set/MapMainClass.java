package com.ak.set;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapMainClass {

	public static void main(String[] args) {
		
		
		HashMap<Integer, Student> hashMap = new HashMap<Integer, Student>();
		
		Student s1 = new Student(101, "Aravind", 90.00, "Tamil");
		
		hashMap.put(1, s1);
		hashMap.put(2, new Student(102, "Ram", 95.00, "English"));
		hashMap.put(3, new Student(103, "Ganesh", 65.00, "Maths"));
		hashMap.put(4, new Student(104, "Ragavan", 65.00, "Maths"));
		
		System.out.println(hashMap);
		System.out.println("Entry Set : " + hashMap.entrySet());
		
		//New Map Created with String and Double Data type
		HashMap<String, Double> hashMap2 = new HashMap<String, Double>();
		
		//Used for loop for get the values in Iteration
		//Entry set is used for get the key values as entry set - Its the type
		
		for (Map.Entry<Integer, Student> entry : hashMap.entrySet()) {
			System.out.println("Get Valuess : " + entry.getValue());
			hashMap2.put(entry.getValue().getName(), entry.getValue().getMark());
			
		}
		
		System.out.println(hashMap2);
		
		System.out.println("*******Tree Map********");
		// Tree Map stored in ascending order with use of Key(ID)
		TreeMap<Integer, String> treeMap = new TreeMap<Integer, String>();
		treeMap.put(45, "A");
		treeMap.put(25, "B");
		treeMap.put(10, "C");
		treeMap.put(20, "E");
		treeMap.put(60, "G");
		
		System.out.println(treeMap);
		
	}

}


