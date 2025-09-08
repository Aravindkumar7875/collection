package com.ak.collection.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		
		ArrayList<Book> arrayList = new ArrayList<Book>();
		
		arrayList.add(new Book(101, "paradise", 350.30, "PL Publishing"));
		arrayList.add(new Book(121, "Money", 320.30, "PL Publishing"));
		arrayList.add(new Book(111, "Kingdom", 3670.30, "PL Publishing"));
		arrayList.add(new Book(141, "Raise", 550.30, "PL Publishing"));
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Sort by : \n 1.Id \n 2.Name \n 3.price");
		
		int value = scan.nextInt();
		
		switch (value) {
		
		case 1: {
			Collections.sort(arrayList, new SortById());
			for (Book book : arrayList) {
				System.out.println(book);
			
				}
			break;
		}
		case 2: {
			Collections.sort(arrayList, new SortByName());
			for (Book book : arrayList) {
				System.out.println(book);
				
				}
			break;
			
		}
		
		default:
			System.out.println("Invalid");
			break;
		}
		
		//Collections.sort(arrayList, new SortById());

	}

}
	
