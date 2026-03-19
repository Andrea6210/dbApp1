package com.example.dbApp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DbApp1Application implements ApplicationRunner {


    @Autowired
    BookRepository bookRepository;
	public static void main(String[] args) {
		SpringApplication.run(DbApp1Application.class, args);
	}



    public void initDb(){
        BookEntity newBook0 = new BookEntity("TheBible","Mondadori","fews",BookStatus.NUOVO,BookType.LIBRO);
        bookRepository.save(newBook0);
        BookEntity newBook1 = new BookEntity("TheBible","Mondadori","333",BookStatus.NUOVO,BookType.LIBRO);
        bookRepository.save(newBook1);
        BookEntity newBook2 = new BookEntity("TheBible","Mondadori","555",BookStatus.NUOVO,BookType.LIBRO);
        bookRepository.save(newBook2);
        BookEntity newBook3 = new BookEntity("TheBible","Mondadori","666",BookStatus.NUOVO,BookType.LIBRO);
        bookRepository.save(newBook3);
        BookEntity newBook4 = new BookEntity("TheBible","Mondadori","777",BookStatus.NUOVO,BookType.LIBRO);
        bookRepository.save(newBook4);
    }
    @Override
    public void run(ApplicationArguments args) throws Exception {
        initDb();
    }
}
