package com.example.dbApp1;

import jakarta.persistence.*;

@Entity
@Table(name="book")
public class BookEntity {

    @Id
    @GeneratedValue
    @Column(name="my_id")
    private Long id;
    @Column(name="name")
    private String name;

    @Column(name="editor")
    private String editor;

    @Column(name="status")
    @Enumerated(EnumType.ORDINAL)
    private BookStatus status;

    @Column(name="type")
    @Enumerated(EnumType.STRING)
    private BookType type;

    @Column(name="isbn",length = 13,unique = true)
    private String isbn;

    private BookEntity(){

    }
    public BookEntity(String name, String editor, String isbn, BookStatus status, BookType type){
        this.name=name;
        this.editor=editor;
        this.isbn=isbn;
        this.status = status;
        this.type = type;
    }
    public Long getId(){

        return id;
    }

    public String getName() {
        return name;
    }


    public String getEditor() {
        return editor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setEditor(String editor) {
        this.editor = editor;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public void setName(String name) {
        this.name = name;
    }

    public BookStatus getStatus() {
        return status;
    }

    public BookType getType() {
        return type;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }

    public void setType(BookType type) {
        this.type = type;
    }
}
