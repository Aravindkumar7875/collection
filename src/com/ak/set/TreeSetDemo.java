package com.ak.set;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {
		
		//Tree Set acts as Binary tree 
		//It gives the result in ascending order by default
		TreeSet<Integer> treeSet = new TreeSet<Integer>();
		treeSet.add(40);
		treeSet.add(10);
		treeSet.add(120);
		treeSet.add(80);
		treeSet.add(100);
		
		System.out.println(treeSet);
		for (Integer integer : treeSet) {
			System.out.println(integer);
		}

		System.out.println("********Navigable Set*********");
		//upcasting the tree set with navigable set
		//Navigable set used for descending Iteration
		//Navigable Set has some methods like get first, last element, ceiling, etc..
		NavigableSet<Integer> navigableSet = new TreeSet<Integer>();
		navigableSet.add(30);
		navigableSet.add(10);
		navigableSet.add(70);
		navigableSet.add(20);
		
		System.out.println(navigableSet);
		System.out.println(navigableSet.ceiling(40));
		System.out.println(navigableSet.floor(25));
		System.out.println(navigableSet.first());
		//poll first method removes the first value of tree 
		//System.out.println(navigableSet.pollFirst());
		System.out.println(navigableSet);
		System.out.println(navigableSet.higher(10));
		System.out.println(navigableSet.lower(10));
		
		System.out.println("****descending Iterator*****");
		//to get the descending order with Iteration, below method is used
		//we just use navigableset.descendingIterator
		//while loop 
		Iterator<Integer> descendingIterator = navigableSet.descendingIterator();
		while(descendingIterator.hasNext()) {
			System.out.println(descendingIterator.next());
			
		}
		
	}

}
