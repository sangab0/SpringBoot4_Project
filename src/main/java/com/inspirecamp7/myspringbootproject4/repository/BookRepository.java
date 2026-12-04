package com.inspirecamp7.myspringbootproject4.repository;

import com.inspirecamp7.myspringbootproject4.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * 과제!
 * [제출2-2] BookRestController + Entity + Repository
 * [제출2-3] RestController + Service + Entity + Repository
 */
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn); // ISBN으로 도서 단건 조회
    List<Book> findByAuthor(String author); // 저자명으로 도서 목록 조회
}
