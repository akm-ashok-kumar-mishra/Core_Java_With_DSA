package com.CollectionFrame;

import java.util.ArrayList;
import java.util.List;

public class Demo2 {
	public static void main(String[] args) {
		List<String> l = new ArrayList<String>();
		l.add("Bibhuti");
		l.add("Babu");
		l.add("Lipu");
		l.add("Baunty");
		//	System.out.println(l);//[Bibhuti, Babu, Lipu, Baunty]
		for (String s : l)
			System.out.println(s);
	}

}
