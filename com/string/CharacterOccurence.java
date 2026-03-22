package com.string;

public class CharacterOccurence {
	public static void main(String[] args) {
		String s = "aaabbcccccdddddd";
		char[] ch = s.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			int count = 1;
			boolean printed = false;// This checks whether this character was already printed before.
			for (int k = 0; k < i; k++) { // This loop checks characters before current index.
				if (ch[i] == ch[k]) {
					printed = true;
					break;
				}
			}

			if (printed)
				continue;
			for (int j = i + 1; j < ch.length; j++) {
				if (ch[i] == ch[j])
					count++;

			}
			System.out.println(ch[i] + " = " + count);
		}

	}
}
