package utils;

import models.Person;

public class Printer {

    public static void printData(Iterable<Person> persons) {
        for (Person p : persons) {
            System.out.println(
                    p.toString() + " earns " + p.getPaymentAmount() + " tenge"
            );
        }
    }
}

