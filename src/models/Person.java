package models;

import interfaces.Payable;

public class Person implements Payable, Comparable<Person> {

    protected int id;
    protected String name;
    protected String surname;

    public Person() {
        this.id = IdGenerator.nextId++;
    }

    public Person(String name, String surname) {
        this.id = IdGenerator.nextId++;
        this.name = name;
        this.surname = surname;
    }

    public int getId() {
        return id;
    }

    public String getPosition() {
        return "Student";
    }

    @Override
    public double getPaymentAmount() {
        return 0;
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }
}
