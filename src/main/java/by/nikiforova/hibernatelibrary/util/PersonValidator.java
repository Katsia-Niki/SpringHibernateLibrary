package by.nikiforova.hibernatelibrary.util;

import by.nikiforova.hibernatelibrary.model.Person;
import by.nikiforova.hibernatelibrary.service.PeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.util.Optional;

@Component
public class PersonValidator implements Validator {

    private PeopleService peopleService;

    @Autowired
    public PersonValidator(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return clazz.equals(Person.class);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Person person = (Person) target;
        Optional<Person> foundPerson = peopleService.findByName(person.getName());

        if(foundPerson.isPresent()) {
            errors.rejectValue("name", "isExist", "Person with this name is exist");
        }
    }
}
