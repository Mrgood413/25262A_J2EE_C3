package lab01;

import java.util.Scanner;

public class Book {
    private int id;
    private String title;
    private String author;
    private double price;

    public Book() {}

    public Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPrice(double price) { this.price = price; }

    
    public void input() {
    Scanner x = new Scanner(System.in);
    System.out.print("Nhập mã sách:");
    this.id = Integer.parseInt(x.nextLine());

    System.out.print("Nhập tên sách:");
    this.title = x.nextLine();

    System.out.print("Nhập Tác giả:");
    this.author = x.nextLine();

    System.out.print("Nhập Đơn giá:");
    this.price = Double.parseDouble(x.nextLine());
}


    
    public void output() {
        System.out.printf(
            "ID: %d | Tên: %s | Tác giả: %s | Giá: %.2f%n",
            id, title, author, price
        );
    }
}
