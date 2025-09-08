package com.ak.collection.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//ArrayList is a class inbuilt
		
		ArrayList<Integer> arrayList = new ArrayList<Integer>();
		arrayList.add(10);
		arrayList.add(20);
		arrayList.add(30);
		arrayList.add(50);
		arrayList.add(20);
		arrayList.add(70);
		arrayList.remove(3);
		System.out.println(arrayList);
		System.out.println(arrayList.get(3));
		
		//List is a parent class hence here we do upcasting; 
		List<Integer> list = new ArrayList<Integer>();
		list.add(100);
		list.add(200);
		list.add(300);
		System.out.println(list);
		arrayList.addAll(list);
		System.out.println(arrayList);
		
		Object[] array = list.toArray();
		for(Object object : array) {
			System.out.println((Integer)object);
		}
		
		Iterator<Integer> iterator = list.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		
		System.out.println("********List Iterator*********");
		ListIterator<Integer> listIterator = list.listIterator();
		while(listIterator.hasNext()) {
			System.out.println(listIterator.next());
		}
		
		System.out.println("********List Iterator-reverse*********");
		while(listIterator.hasPrevious()) {
			System.out.println(listIterator.previous());
		}
		
		
		System.out.println("*******Arrays to List conversion********");
		List<Integer> asList = Arrays.asList(1,2,3,4,5);
		System.out.println(asList);
		
		System.out.println("########Modification not done - Fail Fast ########");
		//While looping we cannot do modification
		//It throws concurrent modification exception error
		for (Integer val : list) {
			System.out.println(val);
			//list.add(1000);
		}
		
		
		System.out.println("**********To modification on looping *****");
		//To do modification on looping we use copyOnWriteArrayList
		// It took the copy of array as original 
		//modification happening in copy
		CopyOnWriteArrayList<Integer> copyOnWriteArrayList = new CopyOnWriteArrayList<Integer>();
		copyOnWriteArrayList.add(10);
		copyOnWriteArrayList.add(20);
		copyOnWriteArrayList.add(30);
		
		for (Integer value : copyOnWriteArrayList) {
			System.out.println(value);
			copyOnWriteArrayList.add(1000);
		}
		System.out.println(copyOnWriteArrayList);
		
	}
	
		
	
	

}
