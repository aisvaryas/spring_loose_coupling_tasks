package com.example.demo;

public class Book {
    private String title;
    private Author author;
    
    public Book() {
    }
    

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }


    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public Author getAuthor() {
        return author;
    }
    public void setAuthor(Author author) {
        this.author = author;
    }


    @Override
    public String toString() {
        return "Book [title=" + title + ", author=" + author + "]";
    }
    
    
}

class Author{
    private String name;

    public void setName(String name) {
        this.name = name;
    }
    

    public Author() {
    }
    
    public Author(String name) {
        this.name = name;
    }


    @Override
    public String toString() {
        return "Author [name=" + name + "]";
    }

    public String getName() {
        return name;
    }

}
