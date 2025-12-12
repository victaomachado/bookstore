package br.com.victor.bookstore.service;

import br.com.victor.bookstore.dtos.BookDTO;
import br.com.victor.bookstore.models.BookModel;
import br.com.victor.bookstore.models.ReviewModel;
import br.com.victor.bookstore.repositories.AuthorRepository;
import br.com.victor.bookstore.repositories.BookRepository;
import br.com.victor.bookstore.repositories.PublisherRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final PublisherRepository publisherRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository, PublisherRepository publisherRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.publisherRepository = publisherRepository;
    }

    public List<BookModel> getAllBooks() {
        return bookRepository.findAll();
    }

    @Transactional
    public BookModel saveBook(BookDTO bookDTO) {
        BookModel book = new BookModel();
        book.setTitle(bookDTO.title());
        book.setPublisher(publisherRepository.findById(bookDTO.publisherId()).get());
        book.setAuthors(authorRepository.findAllById(bookDTO.authorIds()).stream().collect(Collectors.toSet()));

        ReviewModel reviewModel = new ReviewModel();
        reviewModel.setComment(bookDTO.reviewComment());
        reviewModel.setBook(book);
        book.setReview(reviewModel);

        return bookRepository.save(book);
    }

    @Transactional
    public void deleteBook(UUID id) {
        bookRepository.deleteById(id);
    }
}
