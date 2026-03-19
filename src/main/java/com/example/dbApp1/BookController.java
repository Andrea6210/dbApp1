package com.example.dbApp1;

import jakarta.annotation.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    BookRepository bookRepository;

    @GetMapping("/all")
    public Iterable<BookEntity> getAllBooks(){

        return bookRepository.findAll();
    }

    @GetMapping("")
    public List<BookEntity> getBooks(@Nullable @RequestParam String name, @Nullable @RequestParam String editor){
        if(name != null && !name.isBlank()){
            return bookRepository.findByName(name);
        }else
        if(editor != null && !editor.isBlank()){
            return bookRepository.findByEditor(editor);
        }else {
            return new ArrayList<>();
        }


    }

    @GetMapping("/paginated")
    public List<BookEntity> getBooks(@Nullable @RequestParam String name, @Nullable @RequestParam String editor,@Nullable @RequestParam int page,@Nullable @RequestParam int length, @RequestParam boolean ascending){

        Sort sorting = ascending ? Sort.by("name") : Sort.by("name").descending();

        if(editor != null && !editor.isBlank()){
            return bookRepository.findByNameContaining(name, PageRequest.of(page,length, Sort.by("name")));
        }else {
            return new ArrayList<>();
        }


    }
}
