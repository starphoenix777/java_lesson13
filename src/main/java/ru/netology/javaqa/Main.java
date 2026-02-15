package ru.netology.javaqa;

public class Main {

    public static void main(String[] args) {
        Book book = new Book();
        book.setPrice(12_000);
        System.out.println(book.isTooExpensive());


    }
}
