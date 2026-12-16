package com.tka.string_task_1;

public class ReverseSentence {
	public void reverseSentence(String s) {
		String word = "";
		String result = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			char ch = s.charAt(i);
			if (ch != ' ') {
				word = ch + word;

			} else {
				result = result + word + " ";
				word = "";
			}
		}
		result = result + word;
		System.out.println(result);
	}

	public void reverseEachWord(String s) {
		String result = "";
		String word = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch != ' ') {
				word = ch + word;

			} else {
				result = result + word + " ";
				word = "";
			}
		}
		result = result + word;
		System.out.println(result);
	}

	public void removeSpace(String s) {
		String result = "";
		String word = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch != ' ') {
				word = word + ch;
			} else {
				result = result + word;
				word = "";
			}
		}
		result = result + word;
		System.out.println(result);
	}

	public void removeSpecialChar(String s) {
		String result = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z' || ch >= 0 && ch <= 9 || ch == ' ') {
				result = result + ch;
			}
		}
		System.out.println(result + " ");
	}
	
	public void capitalizeFirstLetter(String s) {
		String result="";
		s=s.toLowerCase();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(i==0 || s.charAt(i-1)==' '){
				result = result + Character.toUpperCase(ch);
			}else {
				result = result + ch;
			}
		}
		System.out.println(result);
	}
}
