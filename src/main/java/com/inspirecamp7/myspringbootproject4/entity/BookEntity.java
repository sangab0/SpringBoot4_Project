package com.inspirecamp7.myspringbootproject4.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * 과제!
 * [제출2-2] BookRestController + Entity + Repository
 */
@Entity
@Table(name = "books")
@Getter
@Setter
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "도서 제목은 필수 입력 항목입니다.")
    private String title;

    @Column(nullable = false)
    @NotBlank(message = "저자는 필수 입력 항목입니다.")
    private String author;

    @Column(unique = true, nullable = false)
    @NotBlank(message = "ISBN은 필수 입력 항목입니다.")
    private String isbn;

    @Column(nullable = false)
    @NotNull(message = "출판일은 필수 입력 항목입니다.")
    private LocalDate publishDate;

    @Column(nullable = false)
    @NotNull(message = "가격은 필수 입력 항목입니다.")
    private Integer price;
}