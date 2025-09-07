package io.mkalugin.optimization;

import java.util.*;

public class OptimizationExample {

    public static void main(String[] args) {
        int[] array = {10, 5, 7, 3, 15, 9, 20};
        System.out.println("Max element: " + findMaxOptimized(array));
    }

    /**
     * Optimization - is the process of improving the
     * performance, efficiency, or other characteristics
     * of software code without changing its functionality.
     * The goal of optimization is to make a program run
     * faster while using fewer resources, such as CPU
     * time, memory, or network traffic
     */

    /**
     * Replacing slow algorithms with a more efficient one
     */

    /**
     * Unoptimized example
     */
    public static int findMax(int[] arr){
        if (arr == null || arr.length==0){
            throw new IllegalArgumentException("arr is null or empty");
        }
        int max = arr[0];

        for (int i = 1; i < arr.length; i++){
            if (arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }

    /**
     * This code works correctly, but its performance
     * can be improved, especially for large arrays.
     * A slow algorithm is one with complexity O(n),
     * where n is the length of the array. A more
     * efficient algorithm would be to use an
     * algorithm with linear complexity, such as
     * sorting the array and returning the last
     * element. For this, we can use a built-in
     * sorting method in Java, such as Arrays.sort()
     */

    public static int findMaxOptimized(int[] arr){
        if (arr == null || arr.length==0){
            throw new IllegalArgumentException("arr is null or empty");
        }

        Arrays.sort(arr);
        return arr[arr.length-1];
    }

    /**
     * This code will work faster for large arrays by
     * using efficient sorting and selecting the maximum
     * element from the sorted array. Thus, we have
     * replaced the slow algorithm with a more
     * efficient one, improving the performance of our code.
     */

    /**
     * Using more efficient data structures such as
     * HashMap instead of ArrayList for fast access to elements
     */

    /**
     * In this example, the Library class uses an ArrayList to store books.
     * Each book is added to the end of the list and to access it,
     * it is necessary to perform an index search. The operations of adding,
     * removing, and getting a book are performed in time proportional to
     * O(n), where n is the number of books in the library.
     */

}

class Library {
    private List<Book> books;

    public Library(List<Book> books) {
        books = new ArrayList<>();
    }

    public void addBook(Book book){
        books.add(book);
        System.out.println("New Book added: "
                + book.getTitle());
    }

    public Book getBook(int index){
        if (index >= 0 && index < books.size()){
            return books.get(index);
        } else {
            System.out.println("Invalid index: " + index);
            return null;
        }
    }

    public void removeBook(Book book){
        if (books.remove(book)){
            System.out.println("Book removed: " + book.getTitle());
        } else  {
            System.out.println("Book not found: " + book.getTitle());
        }
    }

    public void displayBooks(){
        System.out.println("Books:");
        for (Book book : books){
            System.out.println(book.getTitle());
        }
    }
}

class Book{
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "Title: " + title
                + ", Author: " + author
                + ", Year: " + year;
    }
}

class LibraryOptimized {
    private Map<String, Book> books;

    public LibraryOptimized(Map<String, Book> books) {
        books = new HashMap<>();
    }

    public void addBook(String title,Book book){
        books.put(title, book);
        System.out.println("Book added: " + book.getTitle());
    }

    public Book getBook(String title){
        return books.get(title);
    }

    public void removeBook(String title){
        if (books.containsKey(title)){
            books.remove(title);
            System.out.println("Book removed: " + title);
        } else {
            System.out.println("Book not found: " + title);
        }
    }

    public void displayBooks(){
        System.out.println("Books:");
        for (Map.Entry<String, Book> entry : books.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

class BookOptimized {
    private String title;
    private int year;

    public BookOptimized(String title, int year) {
        this.title = title;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "Title: " + title;
    }
}