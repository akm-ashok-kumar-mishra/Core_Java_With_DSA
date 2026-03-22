package com.Inheritance;

class F {
	void show1() {
		System.out.println("I am in class F");
	}

}

class G extends F {
	void show2() {
		System.out.println("I am in class G");
	}
}

class H extends F {
	void show3() {
		System.out.println("I am in class H");
	}
}

public class HierarchicalInheritance {
	public static void main(String[] args) {
		F f = new F();
		f.show1();
//		f.show2();
//		f.show3();
		
		G g = new G();
		g.show1();
		g.show2();
//		g.show3();
		
		H h = new H();
		h.show1();
//		h.show2();
		h.show3();
		
		
		

	}

}
