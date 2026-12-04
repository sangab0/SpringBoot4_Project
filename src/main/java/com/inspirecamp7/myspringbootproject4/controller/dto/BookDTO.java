package com.inspirecamp7.myspringbootproject4.controller.dto;

import com.inspirecamp7.myspringbootproject4.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 과제!
 * [제출2-3] RestController + Service + Entity + Repository
 */
public class BookDTO {

    // 도서 등록 요청 DTO
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BookCreateRequest {

        @NotBlank(message = "도서 제목은 필수 입력 항목입니다.")
        private String title;

        @NotBlank(message = "저자는 필수 입력 항목입니다.")
        private String author;

        @NotBlank(message = "ISBN은 필수 입력 항목입니다.")
        private String isbn;

        @NotNull(message = "가격은 필수 입력 항목입니다.")
        @PositiveOrZero(message = "가격은 0 이상이어야 합니다.") // 가격이 음수가 아닌 0 이상의 값인지 검증
        private Integer price;

        @NotNull(message = "출판일은 필수 입력 항목입니다.")
        private LocalDate publishDate;

        // Request DTO → Entity 변환
        public Book toEntity() {
            return Book.builder()
                    .title(title)
                    .author(author)
                    .isbn(isbn)
                    .price(price)
                    .publishDate(publishDate)
                    .build();
        }
    }

    // 도서 수정 요청 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookUpdateRequest {

        @Size(min = 1, message = "도서 제목은 비어 있을 수 없습니다.")
        private String title;

        @Size(min = 1, message = "저자는 비어 있을 수 없습니다.")
        private String author;

        @PositiveOrZero(message = "가격은 0 이상이어야 합니다.") // 가격이 입력된 경우 0 이상의 값인지 검증 (null 허용)
        private Integer price;

        private LocalDate publishDate;
    }

    // 도서 응답 DTO
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BookResponse {

        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        // Entity → Response DTO 변환
        public static BookResponse from(Book book) {
            return BookResponse.builder()
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .isbn(book.getIsbn())
                    .price(book.getPrice())
                    .publishDate(book.getPublishDate())
                    .build();
        }
    }
}
