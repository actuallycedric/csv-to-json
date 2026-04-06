package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class CsvParser {

    public static Student parseRow(String line, int cnt){
        Student s;

        try{
            String[] parts = line.split(",");

            if(parts.length != 4) throw new IllegalArgumentException("Row " + cnt + " is invalid!");

            else{
                s = new Student(parts[0].trim(), Integer.valueOf(parts[1].trim()), Double.valueOf(parts[2].trim()), parts[3].trim());
                return s;
            }

        }
        catch(NumberFormatException e){
            throw new IllegalArgumentException("Row " + cnt + " is invalid!");
        }

    }

    public static List<Student> parse(Path path){

        List<Student> students = new ArrayList<>();
        int cnt = 1;

        try(BufferedReader b = Files.newBufferedReader(path)){
            b.readLine();

            String line;

            while((line = b.readLine()) != null){

                if(line.isEmpty()) continue;

                cnt++;

                Student s = parseRow(line, cnt);

                students.add(s); // !careful for invalid int/doubles
            }
        }
        catch(IOException e){
            System.out.println("Invalid filepath!");
        }

        return students;
    }
}
