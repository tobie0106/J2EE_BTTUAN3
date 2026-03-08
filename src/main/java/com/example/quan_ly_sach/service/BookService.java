package com.example.quan_ly_sach.service;

import com.example.quan_ly_sach.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();

    public List<Book> getAllBooks(){
        return books;
    }

    public void addBook(Book book){
        book.setId((long) (books.size()+1));
        books.add(book);
    }

    public Book getBookById(Long id){
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void updateBook(Book book){
        Book old = getBookById(book.getId());
        old.setTitle(book.getTitle());
        old.setAuthor(book.getAuthor());
    }

    public void deleteBook(Long id){
        books.removeIf(b -> b.getId().equals(id));
    }
}
