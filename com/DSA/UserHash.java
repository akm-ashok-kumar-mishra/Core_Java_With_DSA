package com.DSA;

public class UserHash {

	public static void main(String[] args) {
		HashSet h = new HashSet();
		h.add("Lipu");
		h.add("Ashok");
		h.add("Rajesh");
		h.add("Deepak");
		h.add("12");
		h.add("@!~");
		h.add("@!~");
//		System.out.println(h.contains("Lipu"));
		h.remove("12");
		System.out.println(h.size());
		h.display();
		

	}

}
