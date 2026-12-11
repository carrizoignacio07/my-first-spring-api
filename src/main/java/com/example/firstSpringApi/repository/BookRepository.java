package com.example.firstSpringApi.repository;
import com.example.firstSpringApi.entities.Book;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}