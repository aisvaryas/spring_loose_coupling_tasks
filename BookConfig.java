package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BookConfig {
    
    @Bean(name="author1")
    public Author author() {
        Author a = new Author();
        a.setName("J.K Rowling");
        return a;
    }

    @Bean(name="book1")
    public Book book() {
        Book b = new Book();
        b.setTitle("Harry Potter");
        b.setAuthor(author());

        return b;
    }
}
