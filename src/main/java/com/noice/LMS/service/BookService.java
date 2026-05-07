package com.noice.LMS.service;

import com.noice.LMS.exception.BookException;
import com.noice.LMS.modal.Book;
import com.noice.LMS.payload.dto.BookDTO;
import com.noice.LMS.payload.request.BookSearchRequest;
import com.noice.LMS.payload.response.PageResponse;

import java.util.List;

public interface BookService {

    BookDTO createBook(BookDTO bookDto) throws BookException;
    List<BookDTO> createBooksBulk(List<BookDTO> bookDTOs) throws BookException;
    BookDTO getBookById(Long bookId) throws BookException;
    BookDTO getBookByIsbn(String isbn) throws BookException;
    BookDTO updateBook(Long bookId, BookDTO bookDto) throws BookException;
    void deleteBook(Long bookId) throws BookException;
    void hardDeleteBook(Long bookId) throws BookException;
    PageResponse<BookDTO> searchBooksWithFilters(
            BookSearchRequest searchRequest
    );

    long getTotalActiveBooks();
    long getTotalAvailableBooks();
}
