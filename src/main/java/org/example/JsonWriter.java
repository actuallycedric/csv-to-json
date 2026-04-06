package org.example;

import com.google.gson.*;

import javax.xml.crypto.Data;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class JsonWriter {

    public static void write(List<Student> students, Path outputPath){
        Gson g = new GsonBuilder().setPrettyPrinting().create();

        try(BufferedWriter b = Files.newBufferedWriter(outputPath)){


            Map<String, Object> map = new HashMap<>();

            map.put("totalStudents: ", DataAnalyzer.totalStudents(students));
            map.put("averageGrade: ", DataAnalyzer.averageGrade(students));
            map.put("byMajor: ", DataAnalyzer.byMajors(students));
            map.put("honors: ", DataAnalyzer.honors(students));

            b.write(g.toJson(map));

        }
        catch(IOException e){
            System.out.println("Invalid path!");
        }


    }
}
