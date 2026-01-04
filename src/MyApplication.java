import models.Person;
import utils.DataReader;
import utils.Printer;

import java.util.ArrayList;
import java.util.Collections;

public class MyApplication {

    public static void main(String[] args) {

        ArrayList<Person> people = new ArrayList<>();

        people.addAll(DataReader.readEmployees("C:\\Users\\admin\\IdeaProjects\\assignment 2\\src\\source\\employee_data"));
        people.addAll(DataReader.readStudents("C:\\Users\\admin\\IdeaProjects\\assignment 2\\src\\source\\students.data"));

        Collections.sort(people);
        Printer.printData(people);
    }
}

