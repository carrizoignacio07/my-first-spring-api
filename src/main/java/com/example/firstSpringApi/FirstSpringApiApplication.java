package com.example.firstSpringApi;

import com.example.firstSpringApi.entities.Book;
import com.example.firstSpringApi.repository.BookRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.time.LocalDate;

@SpringBootApplication
public class FirstSpringApiApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(FirstSpringApiApplication.class, args);
		BookRepository repository = context.getBean(BookRepository.class);

		// Create book
		Book hp1 = new Book(null, "Harry Potter and the Philosopher's Stone", "J. K. Rowling", 450, 29.99, LocalDate.of(2018, 12, 1), true);
		Book hp2 = new Book(null, "Harry Potter and the Chamber of Secrets", "J. K. Rowling", 450, 19.99, LocalDate.of(2013, 12, 1), true);
		Book hp3 = new Book(null, "Harry Potter and the Prisoner of Azkaban", "J. K. Rowling", 450, 19.99, LocalDate.of(2013, 12, 1), true);
		Book hp4 = new Book(null, "Harry Potter and the Goblet of Fire", "J. K. Rowling", 450, 19.99, LocalDate.of(2013, 12, 1), true);
		Book hp5 = new Book(null, "Harry Potter and the Order of the Phoenix", "J. K. Rowling", 450, 19.99, LocalDate.of(2013, 12, 1), true);
		Book hp6 = new Book(null, "Harry Potter and the Half-Blood Prince", "J. K. Rowling", 450, 19.99, LocalDate.of(2013, 12, 1), true);
		Book hp7 = new Book(null, "Harry Potter and the Deathly Hallows", "J. K. Rowling", 450, 19.99, LocalDate.of(2013, 12, 1), true);

		// Save books
		repository.save(hp1);
		repository.save(hp2);
		repository.save(hp3);
		repository.save(hp4);
		repository.save(hp5);
		repository.save(hp6);
		repository.save(hp7);

		// Get books
		System.out.println("Books in Database: " + repository.findAll().size());
	}

}
