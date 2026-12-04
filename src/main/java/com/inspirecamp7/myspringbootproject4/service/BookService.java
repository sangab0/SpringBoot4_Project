package com.inspirecamp7.myspringbootproject4.service;

import com.inspirecamp7.myspringbootproject4.controller.dto.BookDTO;
import com.inspirecamp7.myspringbootproject4.entity.Book;
import com.inspirecamp7.myspringbootproject4.exception.BusinessException;
import com.inspirecamp7.myspringbootproject4.exception.ErrorCode;
import com.inspirecamp7.myspringbootproject4.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 과제!
 * [제출2-3] RestController + Service + Entity + Repository
 */
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    // 전체 도서 조회
    public List<BookDTO.BookResponse> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(BookDTO.BookResponse::from)
                .toList();
    }

    // ID로 도서 조회
    public BookDTO.BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        return BookDTO.BookResponse.from(book);
    }

    // ISBN으로 도서 조회
    public BookDTO.BookResponse getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "ISBN", isbn));

        return BookDTO.BookResponse.from(book);
    }

    // 저자명으로 도서 목록 조회
    public List<BookDTO.BookResponse> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author)
                .stream()
                .map(BookDTO.BookResponse::from)
                .toList();
    }

    // 도서 등록
    @Transactional
    public BookDTO.BookResponse createBook(
            BookDTO.BookCreateRequest request) {

        if (bookRepository.findByIsbn(request.getIsbn()).isPresent()) {
            throw new BusinessException(
                    ErrorCode.ISBN_DUPLICATE,
                    request.getIsbn());
        }

        Book book = request.toEntity();
        Book savedBook = bookRepository.save(book);

        return BookDTO.BookResponse.from(savedBook);
    }

    // 도서 정보 수정
    @Transactional
    public BookDTO.BookResponse updateBook(
            Long id, BookDTO.BookUpdateRequest request) {

        Book existBook = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        // 변경이 필요한 필드만 업데이트
        if (request.getTitle() != null) {
            existBook.setTitle(request.getTitle());
        }

        if (request.getAuthor() != null) {
            existBook.setAuthor(request.getAuthor());
        }

        if (request.getPrice() != null) {
            existBook.setPrice(request.getPrice());
        }

        if (request.getPublishDate() != null) {
            existBook.setPublishDate(request.getPublishDate());
        }

        return BookDTO.BookResponse.from(existBook);
    }

    // 도서 삭제
    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        bookRepository.delete(book);
    }
}
