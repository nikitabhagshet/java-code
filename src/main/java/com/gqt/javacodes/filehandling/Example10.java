package com.gqt.javacodes.filehandling;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Example10 {
	public static void main(String [] args) {
		ArrayList<String> al = new ArrayList<String>();
		 al.add("Sachin");
		 al.add("Bhuvi");
		 al.add("virat");
		 al.add("Salt");
		 System.out.println(al);
		 System.out.println("---------------");
		 List<String> res = al.stream().sorted((s1,s2) ->s1.compareTo(s2)).collect(Collectors.toList());
		 System.out.println(res);
	}

}
