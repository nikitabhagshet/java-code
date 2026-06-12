package com.gqt.javacodes.filehandling;

import java.util.ArrayList;

public record Example2() {
	public static void main(String [] args) {
		ArrayList<String> al = new ArrayList<String>();
		 al.add("Sachin");
		 al.add("Dhoni");
		 al.add("Virat");
		 al.add("Rohith");
		 System.out.println(al);
		 System.out.println("---------------");
		 ArrayList<String> res = new ArrayList<String>();
		 for(int i=0; i<al.size(); i++){
			 res.add(al.get(i).toUpperCase());
			 
		 }
		 System.out.println(res);
		 
		 
	}

}