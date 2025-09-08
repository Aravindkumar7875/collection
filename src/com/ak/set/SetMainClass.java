package com.ak.set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class SetMainClass {

	public static void main(String[] args) {
		

		//In Hash Set we use data type Products to ensure the products members
		HashSet<Products> hashSet = new HashSet<Products>();
		
		//Similar to arraylist we just created filled the products object values here
		Products products1 = new Products(100, "chain", 500.20);
		Products products2 = new Products(101, "Lube", 650.20);
		Products products3 = new Products(103, "Gear Box", 800.20);

		//add the objects in hash set
		hashSet.add(products3);
		hashSet.add(products2);
		hashSet.add(products1);
		
		System.out.println(hashSet);
		
		//To Convert Hash Set to ArrayList we just add hashset object inside the arraylist constructor;
		
		ArrayList<Products> arrayList = new ArrayList<Products>(hashSet);
		Collections.sort(arrayList);
		for (Products products : arrayList) {
			System.out.println(products);
			
		}		
	}
}
