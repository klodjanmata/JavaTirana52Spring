package com.protik.javatirana52.Repo;

import com.protik.javatirana52.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepo extends JpaRepository<Book, Integer> {

    Book findBookById(int id);
}
