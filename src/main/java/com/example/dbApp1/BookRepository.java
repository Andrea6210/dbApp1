package com.example.dbApp1;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<BookEntity, Long> {
    List<BookEntity> findByName(String name);

    List<BookEntity> findByEditor(String editor);

    List<BookEntity> findByNameContaining(String editor, Pageable pageable);
}
