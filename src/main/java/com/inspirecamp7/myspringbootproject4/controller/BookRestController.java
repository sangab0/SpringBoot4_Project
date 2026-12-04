package com.inspirecamp7.myspringbootproject4.controller;

import com.inspirecamp7.myspringbootproject4.entity.Book;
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
// BookController와의 API 경로 중복을 방지하기 위해 비활성화함!
//@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookRestController {
    private final BookRepository bookRepository;

    // 새 도서 등록
    @PostMapping
    public Book createBook(@RequestBody Book bookEntity){
        return bookRepository.save(bookEntity);
    }

    // 모든 도서 조회
    @GetMapping
    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    // ID로 특정 도서 조회
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {

        Optional<Book> optionalBook = bookRepository.findById(id);

        return optionalBook
                // 도서가 있으면 객체를 본문에 담아 200으로 반환
                .map(book -> ResponseEntity.ok(book))
                // 도서가 없으면 본문 없이 404로 반환
                .orElse(ResponseEntity.notFound().build());
    }

    // ISBN으로 도서 조회
    @GetMapping("/isbn/{isbn}/")
    public Book getBookByIsbn(@PathVariable String isbn) {

        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() ->
                        new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));
    }

    // 도서 정보 수정
    @PutMapping("/{id}")
    public Book updateBook(
            @PathVariable Long id,
            @Valid @RequestBody Book bookDetail) {
        Book book = bookRepository.findById(id)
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

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));

        bookRepository.delete(book);

        return ResponseEntity.ok("Id = " + id + " 도서가 삭제되었습니다.");
    }
}
