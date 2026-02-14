package com.template;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DataGenerator {
    private static final String FILE_NAME = "numbers.txt";

    public static void generate(int count) throws IOException {
        Random random = new Random();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < count; i++) {
                writer.write(String.valueOf(random.nextInt(10000))); // Random numbers up to 10000
                writer.newLine();
            }
        }
    }

    public static Integer[] read() throws IOException {
        try (Stream<String> lines = Files.lines(Paths.get(FILE_NAME))) {
            List<Integer> numbers = lines.map(Integer::parseInt).collect(Collectors.toList());
            return numbers.toArray(new Integer[0]);
        }
    }
}
