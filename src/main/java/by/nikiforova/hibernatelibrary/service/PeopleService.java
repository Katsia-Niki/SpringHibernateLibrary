package by.nikiforova.hibernatelibrary.service;

import by.nikiforova.hibernatelibrary.model.Book;
import by.nikiforova.hibernatelibrary.model.Person;
import by.nikiforova.hibernatelibrary.repository.PeopleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class PeopleService {

    private final PeopleRepository peopleRepository;

    @Autowired
    public PeopleService(PeopleRepository peopleRepository) {
        this.peopleRepository = peopleRepository;
    }

    public List<Person> findAll() {
        return peopleRepository.findAll();
    }

    public Optional<Person> findById(int id) {
        return peopleRepository.findById(id);
    }

    @Transactional
    public void save(Person person) {
        peopleRepository.save(person);
    }

    @Transactional
    public void updateById(int id, Person updatedPerson) {
        updatedPerson.setId(id);
        peopleRepository.save(updatedPerson);
    }

    @Transactional
    public void deleteById(int id) {
        peopleRepository.deleteById(id);
    }

    public Optional<Person> findByName(String name){
        return peopleRepository.findByName(name);
    }

    public List<Book> getBooksByPersonId(int personId){
        Optional<Person> person = peopleRepository.findById(personId);

        if (person.isPresent()) {
            LocalDate dateNow = LocalDate.now();

            person.get().getTakenBooks().forEach(book -> {
                if (book.getTakenAt().plusDays(10).isBefore(dateNow)) {
                    book.setExpired(true);
                }
            });

            return person.get().getTakenBooks();
        } else {
            return Collections.emptyList();
        }
    }
}
