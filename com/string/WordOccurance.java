package com.string;

public class WordOccurance {
	public static void main(String[] args) {
		String s = "java is easy is java";
		String[] str = s.split(" ");
		boolean[] visited = new boolean[str.length];
		for (int i = 0; i < str.length; i++) {
			if (visited[i])
				continue;
			int count = 1;
			for (int j = i + 1; j < str.length; j++) {
				if (str[i].equals(str[j])) {
					count++;
					visited[j] = true;
				}
			}

			System.out.println(str[i] + " = " + count);
		}

	}

}
