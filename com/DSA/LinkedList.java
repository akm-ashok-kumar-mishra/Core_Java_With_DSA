package com.DSA;

public class LinkedList {
	Node head;
	static int count;
	Node tail;

	public void addFirst(Object ele) {
		Node n = new Node(ele);
		n.next = head;
		head = n;
		count++;
	}

	public void add(Object ele) {
		Node n = new Node(ele);
		if (head == null) {
			head = n;
			count++;
			return;
		}
		Node current = head;
		while (current.next != null)
			current = current.next;
		current.next = n;
		tail = n;
		count++;
	}

	public void addLast(Object ele) {
		Node n = new Node(ele);
		if (head == null) {
			head = n;
		} else {
			tail.next = n;
			tail = n;
		}
		count++;
	}

	public void addIndex(int index, Object ele) {
		if (index < 0 || index > size())
			throw new IndexOutOfBoundsException();
		Node n = new Node(ele);
		Node current = head;
		if (index == 0) {
			addFirst(ele);
			return;
		}
		if (index == size()) {
			addLast(ele);
			return;
		}

		for (int i = 1; i < index; i++)
			current = current.next;
		n.next = current.next;
		current.next = n;
		count++;
	}

	public Object get(int index) {
		if (index < 0 || index >= size())
			throw new IndexOutOfBoundsException();
		Node current = head;
		for (int i = 0; i < index; i++) {
			current = current.next;
		}
		return current.ele;
	}

	public void set(int index, Object key) {
		if (index < 0 || index >= size())
			throw new IndexOutOfBoundsException();
		Node curr = head;
		for (int i = 0; i < index; i++)
			curr = curr.next;
		curr.ele = key;
	}

	public void removeFirst() {
		if (head == null) {
			// Empty list
			System.out.println("nothing to remove.");
			return;
		}
		head = head.next;
		count--;

	}

//		if (head.next == null) {
//			// Only one element
//			head = null;
//			count--;
//			return;
//		}
//
//		head = head.next;
//		count--;
//	}

	public void remove(int index) {
		if (index < 0 || index >= size())
			throw new IndexOutOfBoundsException();
		Node current = head;
		if (index == 0) {
			removeFirst();
			return;
		}
		for (int i = 1; i < index; i++)
			current = current.next;
		current.next = current.next.next;
		count--;
	}

	public void removeLast() {
		if (head == null) {
			// Empty list
			System.out.println("nothing to remove.");
			return;
		}

		if (head.next == null) {
			// Only one element
			head = null;
			count--;
			return;
		}

		// More than one element
		Node current = head;
		while (current.next != tail) {
			current = current.next;
		}

		// current is now the second-to-last node
		current.next = null;
		tail = current;
		count--;
	}

	public boolean isEmpty() {
		return count == 0;
	}

	public int size() {
		return count;
	}

	public boolean contains(Object key) {
		Node current = head;
		while (current != null) {
			if (current.ele.equals(key))
				return true;
			current = current.next;
		}
		return false;
	}

	public void display() {
		if (head == null) {
			System.out.println("no element present");
			return;
		}
		Node current = head;
		while (current != null) {
			System.out.println(current.ele);
			current = current.next;
		}
	}

	public void displayRev() {
		if (head == null) {
			System.out.println("no element present");
			return;
		}
		Node prev = null;
		Node curr = head;
		Node next = null;

		while (curr != null) {
			next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}

		head = prev;
		Node temp = head;
		while (temp != null) {
			System.out.println(temp.ele);
			temp = temp.next;
		}
	}

	// Method to swap two nodes by values x and y
	void swapNodes(Object x, Object y) {
		// If x and y are same, no need to swap
		if (x == y)
			return;

		// Search for x (keep track of prevX and currX)
		Node prevX = null, currX = head;
		while (currX != null && currX.ele != x) {
			prevX = currX;
			currX = currX.next;
		}

		// Search for y (keep track of prevY and currY)
		Node prevY = null, currY = head;
		while (currY != null && currY.ele != y) {
			prevY = currY;
			currY = currY.next;
		}

		// If either x or y is not present, return
		if (currX == null || currY == null)
			return;

		// If x is not head of list
		if (prevX != null) {
			prevX.next = currY;
		} else {
			head = currY;
		}

		// If y is not head of list
		if (prevY != null) {
			prevY.next = currX;
		} else {
			head = currX;
		}

		// Swap next pointers
		Node temp = currX.next;
		currX.next = currY.next;
		currY.next = temp;
	}

	public void rotateAntiClock(int n) {
		int k = n % size();
		for (int i = 1; i <= k; i++) {
			tail.next = head;
			head = tail;
			Node curr = head;
			while (curr.next != tail)
				curr = curr.next;
			curr.next = null;
			tail = curr;
		}
	}

	public void rotateClock(int n) {
		int r = n % size();
		for (int i = 1; i <= r; i++) {
			Node front = head;
			head = head.next;
			tail.next = front;
			tail = front;
			tail.next = null;
		}
	}

	public void rotateclock(int n) {
		int r = n % size();
		for (int i = 1; i <= r; i++) {

			tail.next = head;
			tail = head;
			head = head.next;
			tail.next = null;
		}
	}

	public Node findMiddle(Node head) {
		if (head == null)
			return null;

		Node slow = head;
		Node fast = head;

		while (fast != null && fast.next != null) {
			slow = slow.next; // move one step
			fast = fast.next.next; // move two steps
		}
		return slow; // slow is now at the middle
	}

}