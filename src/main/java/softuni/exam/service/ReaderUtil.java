package softuni.exam.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ReaderUtil {

    public static String readFileContents(String file) throws IOException {
        Path path = Path.of("src/main/resources/files/json/" + file);
        List<String> lines = Files.readAllLines(path);

        return String.join("\n", lines);
    }
}
