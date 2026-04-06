package org.example;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CsvParserTest {

    @Test
    void isEmpty(){
        assertTrue(CsvParser.parse(Path.of("logs/empty.csv")).isEmpty());
    }

}