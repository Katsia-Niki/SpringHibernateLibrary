package by.nikiforova.hibernatelibrary.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.Objects;
import java.util.StringJoiner;

@Entity
@Table(name = "book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @NotEmpty (message = "title should not be empty")
    @Size(min = 2, max = 100, message = "Название книги должно быть от 2 до 100 символов")
    @Column(name = "title")
    private String title;

    @NotEmpty (message = "author should not be empty")
    @Size(min = 2, max = 50, message = "Имя автора должно быть от 2 до 50 символов")
    @Column(name = "author")
    private String author;

    @Min(value = 1500, message = "Год должен быть больше 1500")
    @Column(name = "year")
    private int year;

    @ManyToOne
    @JoinColumn(name = "person_id", referencedColumnName = "id")
    private Person owner;

    @Column(name = "taken_at")
    private LocalDate takenAt;

    @Transient
    private boolean expired;

    public Book() {}

    public Book(int id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person person) {
        this.owner = person;
    }

    public LocalDate getTakenAt() {
        return takenAt;
    }

    public void setTakenAt(LocalDate takenAt) {
        this.takenAt = takenAt;
    }

    public boolean isExpired() {
        return expired;
    }

    public void setExpired(boolean expired) {
        this.expired = expired;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return id == book.id && year == book.year && Objects.equals(title, book.title) && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, author, year);
    }

    @Override
    public String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "Book{", "}");
        stringJoiner.add("bookId=" + id);
        stringJoiner.add("title=" + title);
        stringJoiner.add("author=" + author);
        stringJoiner.add("year=" + year);
        return stringJoiner.toString();
    }
}
