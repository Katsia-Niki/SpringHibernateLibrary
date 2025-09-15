package by.nikiforova.hibernatelibrary.service;

import by.nikiforova.hibernatelibrary.model.Book;
import by.nikiforova.hibernatelibrary.model.Person;
import by.nikiforova.hibernatelibrary.repository.BooksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class BookService {

    private final BooksRepository booksRepository;

    @Autowired
    public BookService(BooksRepository booksRepository) {
        this.booksRepository = booksRepository;
    }

    public List<Book> findAll(boolean sortByYear) {
        if (sortByYear) {
            return booksRepository.findAll(Sort.by("year"));
        } else {
            return booksRepository.findAll();
        }
    }

    public List<Book> findWithPagination(Integer page, Integer booksPerPage, boolean sortByYear) {
        if (sortByYear) {
            return booksRepository.findAll(PageRequest.of(page, booksPerPage, Sort.by("year"))).getContent();
        } else {
            return booksRepository.findAll(PageRequest.of(page, booksPerPage)).getContent();
        }
    }

    public Optional<Book> findById(int id) {
        return booksRepository.findById(id);
    }

    @Transactional
    public Book save(Book book) {
        return booksRepository.save(book);
    }

    public List<Book> searchByTitle(String title) {
        return booksRepository.findByTitleIgnoreCaseStartingWith(title);
    }

    @Transactional
    public void deleteById(int id) {
        booksRepository.deleteById(id);
    }

    @Transactional
    public void update(int id, Book updatedBook) {
        Optional<Book> bookToBeUpdated = booksRepository.findById(id);
        if (bookToBeUpdated.isPresent()) {
            updatedBook.setId(id);
            updatedBook.setOwner(bookToBeUpdated.get().getOwner());
        }
        booksRepository.save(updatedBook);
    }

    public Optional<Person> getBookOwner(int id) {
        return booksRepository.findById(id).map(Book::getOwner);
    }

    @Transactional
    public void assign(int bookId, Person person) {
        booksRepository.findById(bookId).ifPresent(book -> {
            book.setOwner(person);
            book.setTakenAt(LocalDate.now());
        });
    }

    @Transactional
    public void release(int bookId) {
        booksRepository.findById(bookId).ifPresent(book -> {
            book.setTakenAt(null);
            book.setOwner(null);
        });
    }
}
