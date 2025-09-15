package by.nikiforova.hibernatelibrary.dao;

import org.springframework.stereotype.Component;

@Component
public class PersonDAO {

//    private final JdbcTemplate jdbcTemplate;
//
//    @Autowired
//    public PersonDAO(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }
//
//    public List<Person> index() {
//        return jdbcTemplate.query("SELECT * FROM Person", new BeanPropertyRowMapper<>(Person.class));
//    }
//
//    public Optional<Person> show(int id) {
//        return jdbcTemplate.query("SELECT * FROM Person WHERE id=?", new Object[]{id}, new BeanPropertyRowMapper<>(Person.class))
//                .stream().findAny();
//    }
//
//    public void save(Person person) {
//        jdbcTemplate.update("INSERT INTO Person(name, birth_year) VALUES(?, ?)", person.getName(), person.getBirthYear());
//    }
//
//    public void update(int id, Person updatedPerson) {
//        jdbcTemplate.update("UPDATE Person SET name=?, birth_year=? WHERE id=?", updatedPerson.getName(),
//                updatedPerson.getBirthYear(), id);
//    }
//
//    public void delete(int id) {
//        jdbcTemplate.update("DELETE FROM Person WHERE id=?", id);
//    }
//
//    public Optional<Person> getPersonByName(String name) {
//        return  jdbcTemplate.query("SELECT * FROM Person WHERE name=?", new Object[]{name},
//                        new BeanPropertyRowMapper<>(Person.class)).stream().findAny();
//    }
//
//    public List<Book>  getBooksByPersonId(int id) {
//        return jdbcTemplate.query("SELECT * FROM Book WHERE person_id=?", new Object[]{id}, new BeanPropertyRowMapper<>(Book.class));
//    }
}
