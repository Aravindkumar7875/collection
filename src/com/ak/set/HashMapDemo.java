package com.ak.set;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

	public static void main(String[] args) {
		
		//HashMap upcasted by Map
		Map<Integer, String> map = new HashMap<Integer, String>();
		map.put(5, "five");
		map.put(3, "three");
		map.put(1, "one");
		map.put(6, "six");
		map.put(7, "seven");
		
		 System.out.println(map);
		 System.out.println(map.get(5));
		 //Key set returns the keys as set, No duplicates alowed
		 System.out.println(map.keySet());
		 //returns the value as set not object
		 System.out.println(map.entrySet());

		 for (String string : args) {
			
		}

		 //Same as normal enhanced for loop above, We just use entry Interface implemented by map Interface
		 //Entry is an Interface of Map
		 //Entry interface is extracted from util.package
		 //This For loop is used for fetch the value of map entry set
		 //Entry Set returns the value as entries set type like [1=one, 2=two]
		 
		 for (Map.Entry<Integer, String> entry : map.entrySet()) {
			 System.out.println(entry.getValue());
			
		}
		 
		 
	}

}
