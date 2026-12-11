package com.example.firstSpringApi.service;

import com.example.firstSpringApi.entities.Book;

import java.time.LocalDate;

public class BookSeed {
    Book book1 = new Book(null, "Homo Deus", "Yuval Noah", 450, 29.99, LocalDate.of(2018, 12, 1), true);
    Book book2 = new Book(null, "Homo Sapiens", "Yuval Noah", 450, 19.99, LocalDate.of(2013, 12, 1), true);
}
