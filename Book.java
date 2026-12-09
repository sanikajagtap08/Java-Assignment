package com.tka.constructor_2;

import java.util.Scanner;

public class Book {
	private int bookId;
	private String bookName;
	private String bookType;
	private double price;

	public Book() {
		acceptBookData();
		showBookData();
	}

	public Book(int id, String name, String type, double p) {
		setBookId(id);
		setBookName(name);
		setBookType(type);
		setPrice(p);
		showBookData();
	}

	public void setBookId(int id) {
		bookId = id;
	}

	public int getBookId() {
		return bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String name) {
		bookName = name;
	}

	public String getBookType() {
		return bookType;
	}

	public void setBookType(String type) {
		bookType = type;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double p) {
		price = p;
	}

	public void acceptBookData() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter book id");
		setBookId(sc.nextInt());
		System.out.println("Enter book name");
		setBookName(sc.next());
		sc.nextLine();
		System.out.println("Enter book type");
		setBookType(sc.next());
		sc.nextLine();
		System.out.println("Enter book price");
		setPrice(sc.nextDouble());
	}

	public void showBookData() {
		System.out.println("--------------");
		System.out.println("Book Id:" + getBookId());
		System.out.println("Book name:" + getBookName());
		System.out.println("Book type:" + getBookType());
		System.out.println("Book price:" + getPrice());
	}
}
