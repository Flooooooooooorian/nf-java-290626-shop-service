package streams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class Bonus {
    static void main() throws IOException {

        List<Student> strings = Files.lines(Path.of("students.csv"))
                .peek(element -> System.out.println(element))
                .skip(1)
                .filter(line -> !line.isEmpty())
                .distinct()
                .map(line -> line.split(","))
                .map(lineAsArray -> new Student(
                        Integer.parseInt(lineAsArray[0]),
                        lineAsArray[1],
                        Integer.parseInt(lineAsArray[2]),
                        Integer.parseInt(lineAsArray[3])))
                .toList();


        System.out.println("---");
        strings.forEach(element -> System.out.println(element));
    }
}
