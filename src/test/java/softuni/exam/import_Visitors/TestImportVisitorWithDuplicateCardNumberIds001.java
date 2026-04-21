package softuni.exam.import_Visitors;
//TestImportVisitorWithDuplicateCardNumberIds001

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.jdbc.Sql;
import softuni.exam.service.impl.VisitorServiceImpl;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
public class TestImportVisitorWithDuplicateCardNumberIds001 {

    @Autowired
    private VisitorServiceImpl visitorService;

    @Sql({"/countries-test-imports.sql", "/attractions-test-imports.sql", "/personal_data-test-imports.sql"})
    @Test
    void importVisitorWithDuplicateCardId() throws IOException, NoSuchFieldException, IllegalAccessException {

        rewriteFileForTest();
        String actual = visitorService.importVisitors();
        String[] actualSplit = actual.split("\\r\\n?|\\n");
        String expected = """
                Successfully imported visitor John Smith
                Invalid visitor""";
        String[] expectedSplit = expected.split("\\r\\n?|\\n");

        returnOriginalValue();
        Assertions.assertArrayEquals(expectedSplit, actualSplit);
    }

    private void rewriteFileForTest() {
        File originalJsonFile = getOriginalFile();

        String testJSON = """
                [
                  {
                    "firstName": "John",
                    "lastName": "Smith",
                    "attractionId": 12,
                    "countryId": 73,
                    "personalDataId": 61
                  },
                  {
                    "firstName": "Smith",
                    "lastName": "Johnson",
                    "attractionId": 10,
                    "countryId": 83,
                    "personalDataId": 61
                  }
                ]""";

        try {
            FileWriter f2 = new FileWriter(originalJsonFile, false);
            f2.write(testJSON);
            f2.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private File getOriginalFile() {
        return new File("src/main/resources/files/json/visitors.json");
    }

    private void returnOriginalValue() {

        try {
            FileWriter f2 = new FileWriter(getOriginalFile(), false);
            String testOriginalFile = Files.readString(Path.of("src/test/resources/original-files/visitors.json"));
            f2.write(testOriginalFile);
            f2.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
