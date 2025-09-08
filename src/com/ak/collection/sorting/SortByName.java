package com.ak.collection.sorting;

import java.util.Comparator;

public class SortByName implements Comparator<Book> {

	@Override
	public int compare(Book o1, Book o2) {
		
		//compare to method is implemented by default using string extension class
		//we use compare to method because of string
		//we use getName() method because variable of name in pojo class is private, we using the method in another class hence getNmae method used
		
		return o1.getName().compareTo(o2.getName());
	}
	
	

}
