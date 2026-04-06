package org.example;

import java.nio.file.Path;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Path path = Path.of("logs/students.csv");
        Path empty = Path.of("logs/empty.csv");

        List<Student> list = CsvParser.parse(path);

        JsonWriter.write(list, empty);
    }
}