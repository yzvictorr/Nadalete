package br.com.nadalete;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class SalaryCalculatorTest {

    @Test
    void shouldCalculateDeveloperSalaryAbove3000() {

        Employee employee = new Employee(
                "Victor",
                "victor@email.com",
                4000,
                Cargo.DESENVOLVEDOR
        );

        SalaryCalculator calculator = new SalaryCalculator();

        assertEquals(3200, calculator.calculate(employee));
    }

    @Test
    void shouldCalculateDeveloperSalaryBelow3000() {

        Employee employee = new Employee(
                "Victor",
                "victor@gmail.com",
                2000,
                Cargo.DESENVOLVEDOR
        );

        SalaryCalculator calculator = new SalaryCalculator();

        assertEquals(1800, calculator.calculate(employee));
    }

    @Test
    void shouldCalculateManagerSalary() {

        Employee employee = new Employee(
                "Victor",
                "victor@gmail.com",
                6000,
                Cargo.GERENTE
        );

        SalaryCalculator calculator = new SalaryCalculator();

        assertEquals(4200, calculator.calculate(employee));
    }
}