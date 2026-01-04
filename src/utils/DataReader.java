package utils;

import models.*;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class DataReader {

    public static ArrayList<Person> readEmployees(String path) {
        ArrayList<Person> list = new ArrayList<>();

        try (Scanner sc = new Scanner(new File(path))) {
            while (sc.hasNext()) {
                String name = sc.next();
                String surname = sc.next();
                String position = sc.next();
                double salary = sc.nextDouble();

                list.add(new Employee(name, surname, position, salary));
            }
        } catch (Exception e) {
            System.out.println("Error reading employee file");
        }

        return list;
    }

    public static ArrayList<Person> readStudents(String path) {
        ArrayList<Person> list = new ArrayList<>();

        try (Scanner sc = new Scanner(new File(path))) {
            while (sc.hasNext()) {
                String name = sc.next();
                String surname = sc.next();
                double gpa = sc.nextDouble();

                list.add(new Student(name, surname, gpa));
            }
        } catch (Exception e) {
            System.out.println("Error reading student file");
        }

        return list;
    }
}

