package br.com.nadalete;

import java.util.ArrayList;
import java.util.List;

public class PersonDAO {

    public void save(Person p) {

        List<String> errors = isValidToInclude(p);

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(errors.toString());
        }

        System.out.println("Person saved");
    }

    public List<String> isValidToInclude(Person p) {

        List<String> errors = new ArrayList<>();

        if (p.getName() == null ||
                !p.getName().matches("^[A-Za-z]+(\\s[A-Za-z]+)+$")) {

            errors.add("Invalid name");
        }

        if (p.getAge() < 1 || p.getAge() > 200) {
            errors.add("Invalid age");
        }

        if (p.getEmails() == null || p.getEmails().isEmpty()) {

            errors.add("Person must have at least one email");

        } else {

            for (Email email : p.getEmails()) {

                if (email.getName() == null ||
                        !email.getName().matches("^[^@]+@[^@]+\\.[^@]+$")) {

                    errors.add("Invalid email");
                }
            }
        }

        return errors;
    }
}