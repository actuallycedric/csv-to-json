package org.example;

import java.util.*;
import java.util.Optional;
import java.util.stream.Collectors;


public class DataAnalyzer {

    public static List<String> honors(List<Student> students){
        // honors students by grade descending

        List<String> honorStudents = students.stream()
                .filter(s -> s.grade() >= 3.5)
                .sorted((s1, s2) -> Double.compare(s2.grade(), s1.grade()))
                .map(Student::name)
                .collect(Collectors.toList());


        return honorStudents;
    }

    public static double averageGrade(List<Student> students){
        Optional<Double> gradeAvg = students.stream().map(s -> s.grade()).reduce((a, b) -> a+b);

        return gradeAvg.get() / students.size();
    }

    public static List<List<Student>> byMajors(List<Student> students){

        // group by major
        Set<String> uniqueMajors = students.stream().map(Student::major).collect(Collectors.toSet());
        List<List<Student>> byMajors = new ArrayList<>();

        uniqueMajors.forEach(major -> byMajors.add(students.stream().filter(student -> student.major().equals(major)).collect(Collectors.toList())));

        return byMajors;
    }

    public static int totalStudents(List<Student> students){
        return students.size();
    }


}
