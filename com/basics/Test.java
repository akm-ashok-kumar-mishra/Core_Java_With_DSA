//package com.basics;
//
//public class Test {
//	
//
//	public static void main(Integer[] args) /*
//											  correct syntax of method but incorrect syntax of main() method. 
//											  Run time error
//											 */
//	{
//		System.out.println(10);
//
//	}
//
//	static public void main(String[] args) /*
//											 This is correct because we can change the sequence of static & public.
//											 */
//	{
//
//	}
//
//	public void static main(String[] args) /* Incorrect & CTE because 
//	                                         method syntax is incorrect as java always needs  
//	                                         method name after return type */
//	 {
//		 
//		
//	}
//
//	public static void xyz(String[] args) {// not compile because main method not found
//
//	}
//
//	public static void main(String[] args) { // This is main method & java compile the program
//
//	}
//
//	public static void main(String[] xyz) { // correct syntax
//
//	}
//
//	public static void main(String... args) {/* (correct syntax(called as var args)
//	                                          but we should use always 3 dots only)) */
//
//	}
//
//}