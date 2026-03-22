package com.BST;

import java.util.Scanner;

public class BinaryTree {
	Node root;
	Scanner sc = new Scanner(System.in);

	public void populate() {
		System.out.print("Enter root element: ");
		root = new Node(sc.nextInt());
		populate(root);
	}

	public void populate(Node n) {
		System.out.print("Do you want to insert LEFT of " + n.key + " (true/false): ");
		boolean left = sc.nextBoolean();

		if (left) {
			System.out.print("Enter value for LEFT of " + n.key + ": ");
			n.left = new Node(sc.nextInt());
			populate(n.left);
		}

		System.out.print("Do you want to insert RIGHT of " + n.key + " (true/false): ");
		boolean right = sc.nextBoolean();

		if (right) {
			System.out.print("Enter value for RIGHT of " + n.key + ": ");
			n.right = new Node(sc.nextInt());
			populate(n.right);
		}
	}

	public void display() {
		display(root, 0);
	}

	private void display(Node n, int level) {
		if (n == null)
			return;

		display(n.right, level + 1);

		if (level != 0) {
			for (int i = 0; i < level - 1; i++) {
				System.out.print("|\t");
			}
			System.out.println("-----> " + n.key);
		} else {
			System.out.println(n.key);
		}

		display(n.left, level + 1);
	}
}
