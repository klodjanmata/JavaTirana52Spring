package com.protik.javatirana52.Service;

import com.protik.javatirana52.Entity.Book;
import com.protik.javatirana52.Repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    public List<Book> findAll() {
        return bookRepo.findAll();
    }

    private Book findOne(Integer id) {
        return bookRepo.findById(id).orElse(null);
    }
    public Book getStudentById(Integer id) {
        return bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public Book saveStudent(Book Book) {
        return bookRepo.save(Book);
    }

    public void deleteStudent(Integer id) {
        bookRepo.deleteById(id);
    }


}
