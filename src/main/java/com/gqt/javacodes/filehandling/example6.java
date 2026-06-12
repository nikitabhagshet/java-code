package com.gqt.javacodes.filehandling;
import java.util.ArrayList;
public class example6 {
	
		public static void main(String [] args) {
			ArrayList<String> al = new ArrayList<String>();
			 al.add("Sachin");
			 al.add("Bhuvi");
			 al.add("virat");
			 al.add("Salt");
			 System.out.println(al);
			 System.out.println("---------------");
			 long count = al.stream().filter(s->s.length()==5).count();
			 System.out.println(count);
		

	}
}
