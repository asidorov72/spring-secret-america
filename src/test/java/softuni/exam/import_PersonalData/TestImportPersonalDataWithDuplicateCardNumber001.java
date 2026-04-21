package softuni.exam.import_PersonalData;
//TestImportPersonalDataWithDuplicateCardNumber001

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import softuni.exam.service.impl.PersonalDataServiceImpl;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
public class TestImportPersonalDataWithDuplicateCardNumber001 {

    @Autowired
    private PersonalDataServiceImpl personalDataService;

    @Test
    void importPersonalDataWithDuplicateCardNumber() throws IOException, NoSuchFieldException, IllegalAccessException {

        rewriteFileForTest();
        String actual = personalDataService.importPersonalData();
        String[] actualSplit = actual.split("\\r\\n?|\\n");
        String expected = """
                Successfully imported personal data for visitor with card number 123456789
                Invalid personal data""";
        String[] expectedSplit = expected.split("\\r\\n?|\\n");

        returnOriginalValue();
        Assertions.assertArrayEquals(expectedSplit, actualSplit);
    }

    private void rewriteFileForTest() {
        File originalJsonFile = getOriginalFile();

        String testJSON = """
                [
                  {
                    "age": 33,
                    "gender": "M",
                    "birthDate": "1991-05-12",
                    "cardNumber": "123456789"
                  },
                  {
                    "age": 37,
                    "gender": "M",
                    "birthDate": "1987-04-04",
                    "cardNumber": "123456789"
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
        return new File("src/main/resources/files/json/personal_data.json");
    }

    private void returnOriginalValue() {

        try {
            FileWriter f2 = new FileWriter(getOriginalFile(), false);
            String testOriginalFile = Files.readString(Path.of("src/test/resources/original-files/personal_data.json"));
            f2.write(testOriginalFile);
            f2.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
