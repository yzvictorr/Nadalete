package br.com.nadalete;

public class Employee {

    private String name;
    private String email;
    private double baseSalary;
    private Cargo cargo;

    public Employee(String name, String email, double baseSalary, Cargo cargo) {
        this.name = name;
        this.email = email;
        this.baseSalary = baseSalary;
        this.cargo = cargo;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public Cargo getCargo() {
        return cargo;
    }
}