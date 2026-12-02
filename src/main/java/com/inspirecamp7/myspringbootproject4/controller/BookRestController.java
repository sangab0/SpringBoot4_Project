package com.inspirecamp7.myspringbootproject4.controller;

import com.inspirecamp7.myspringbootproject4.entity.BookEntity;
import com.inspirecamp7.myspringbootproject4.exception.BusinessException;
import com.inspirecamp7.myspringbootproject4.repository.BookRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * 과제!
 * [제출2-2] BookRestController + Entity + Repository
 */
@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookRestController {
    private final BookRepository bookRepository;

    // 새 도서 등록
    @PostMapping
    public BookEntity createBook(@RequestBody BookEntity bookEntity){
        return bookRepository.save(bookEntity);
    }

    // 모든 도서 조회
    @GetMapping
    public List<BookEntity> getBooks() {
        return bookRepository.findAll();
    }

    // ID로 특정 도서 조회
    @GetMapping("/{id}")
    public ResponseEntity<BookEntity> getBookById(@PathVariable Long id) {

        Optional<BookEntity> optionalBook = bookRepository.findById(id);

        return optionalBook
                // 도서가 있으면 객체를 본문에 담아 200으로 반환
                .map(book -> ResponseEntity.ok(book))
                // 도서가 없으면 본문 없이 404로 반환
                .orElse(ResponseEntity.notFound().build());
    }

    // ISBN으로 도서 조회
    @GetMapping("/isbn/{isbn}/")
    public BookEntity getBookByIsbn(@PathVariable String isbn) {

        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() ->
                        new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));
    }

    // 도서 정보 수정
    @PutMapping("/{id}")
    public BookEntity updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookEntity bookDetail) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));

        book.setTitle(bookDetail.getTitle());
        book.setAuthor(bookDetail.getAuthor());
        book.setIsbn(bookDetail.getIsbn());
        book.setPublishDate(bookDetail.getPublishDate());
        book.setPrice(bookDetail.getPrice());

        return bookRepository.save(book);
    }

    // 도서 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {

        BookEntity book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));

        bookRepository.delete(book);

        return ResponseEntity.ok("Id = " + id + " 도서가 삭제되었습니다.");
    }
}
