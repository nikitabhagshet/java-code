package com.gqt.javacodes.filehandling;

import java.util.ArrayList;
import java.util.Collections;

public class Example9 {
	public static void main(String [] args) {
		ArrayList<String> al = new ArrayList<String>();
		 al.add("Sachin");
		 al.add("Bhuvi");
		 al.add("virat");
		 al.add("Salt");
		 System.out.println(al);
		 System.out.println("---------------");
		 Collections.sort(al);
		 System.out.println(al);
		 
	}

}
