package br.com.nadalete;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PersonDAOTest {

    @Test
    void shouldValidateCorrectPerson() {

        Person person = new Person(
                1,
                "Victor Rodrigues",
                21,
                List.of(
                        new Email(1, "victor@email.com")
                )
        );

        PersonDAO dao = new PersonDAO();

        assertTrue(dao.isValidToInclude(person).isEmpty());
    }

    @Test
    void shouldReturnInvalidName() {

        Person person = new Person(
                1,
                "Victor123",
                21,
                List.of(
                        new Email(1, "victor@email.com")
                )
        );

        PersonDAO dao = new PersonDAO();

        assertFalse(dao.isValidToInclude(person).isEmpty());
    }

    @Test
    void shouldReturnInvalidAge() {

        Person person = new Person(
                1,
                "Victor Rodrigues",
                0,
                List.of(
                        new Email(1, "victor@email.com")
                )
        );

        PersonDAO dao = new PersonDAO();

        assertFalse(dao.isValidToInclude(person).isEmpty());
    }

    @Test
    void shouldReturnInvalidEmail() {

        Person person = new Person(
                1,
                "Victor Rodrigues",
                21,
                List.of(
                        new Email(1, "emailinvalido")
                )
        );

        PersonDAO dao = new PersonDAO();

        assertFalse(dao.isValidToInclude(person).isEmpty());
    }

    @Test
    void shouldReturnErrorWhenPersonHasNoEmail() {

        Person person = new Person(
                1,
                "Victor Rodrigues",
                21,
                List.of()
        );

        PersonDAO dao = new PersonDAO();

        assertFalse(dao.isValidToInclude(person).isEmpty());
    }
}