package softuni.exam.readFile;
//TestPersonalDataServiceReadFromFile

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import softuni.exam.service.impl.PersonalDataServiceImpl;

import java.io.IOException;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
public class TestPersonalDataServiceReadFromFile {

    @Autowired
    private PersonalDataServiceImpl personalDataService;

    @Test
    void readPersonalDataFromFile() throws IOException {
        String expected = """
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
                  },
                  {
                    "age": 22,
                    "gender": "F",
                    "birthDate": "2002-03-22",
                    "cardNumber": "987654321"
                  },
                  {
                    "age": 34,
                    "gender": "M",
                    "birthDate": "1990-11-15",
                    "cardNumber": "234567890"
                  },
                  {
                    "age": 29,
                    "gender": "F",
                    "birthDate": "1995-07-23",
                    "cardNumber": "345678901"
                  },
                  {
                    "age": 56,
                    "gender": "M",
                    "birthDate": "1968-01-30",
                    "cardNumber": "456789012"
                  },
                  {
                    "age": 41,
                    "gender": "F",
                    "birthDate": "1983-08-19",
                    "cardNumber": "567890123"
                  },
                  {
                    "age": 63,
                    "gender": "M",
                    "birthDate": "1961-09-14",
                    "cardNumber": "678901234"
                  },
                  {
                    "age": 77,
                    "gender": "F",
                    "birthDate": "1947-12-10",
                    "cardNumber": "789012345"
                  },
                  {
                    "age": 54,
                    "gender": "M",
                    "birthDate": "1970-04-05",
                    "cardNumber": "890123456"
                  },
                  {
                    "age": 31,
                    "gender": "F",
                    "birthDate": "1993-02-28",
                    "cardNumber": "901234567"
                  },
                  {
                    "age": 48,
                    "gender": "M",
                    "birthDate": "1976-06-20",
                    "cardNumber": "102345678"
                  },
                  {
                    "age": 26,
                    "gender": "F",
                    "birthDate": "1998-10-16",
                    "cardNumber": "213456789"
                  },
                  {
                    "age": 37,
                    "gender": "M",
                    "birthDate": "1987-11-25",
                    "cardNumber": "324567890"
                  },
                  {
                    "age": 52,
                    "gender": "F",
                    "birthDate": "1972-01-05",
                    "cardNumber": "435678901"
                  },
                  {
                    "age": 41,
                    "gender": "M",
                    "birthDate": "1983-07-14",
                    "cardNumber": "546789012"
                  },
                  {
                    "age": 23,
                    "gender": "F",
                    "birthDate": "2001-04-22",
                    "cardNumber": "657890123"
                  },
                  {
                    "age": 35,
                    "gender": "M",
                    "birthDate": "1989-03-17",
                    "cardNumber": "768901234"
                  },
                  {
                    "age": 49,
                    "gender": "F",
                    "birthDate": "1975-08-10",
                    "cardNumber": "879012345"
                  },
                  {
                    "age": 60,
                    "gender": "M",
                    "birthDate": "1964-02-01",
                    "cardNumber": "980123456"
                  },
                  {
                    "age": 27,
                    "gender": "F",
                    "birthDate": "1997-11-30",
                    "cardNumber": "123456780"
                  },
                  {
                    "age": 62,
                    "gender": "M",
                    "birthDate": "1962-12-12",
                    "cardNumber": "234567891"
                  },
                  {
                    "age": 42,
                    "gender": "F",
                    "birthDate": "1982-05-09",
                    "cardNumber": "345678902"
                  },
                  {
                    "age": 30,
                    "gender": "M",
                    "birthDate": "1994-06-23",
                    "cardNumber": "456789013"
                  },
                  {
                    "age": 46,
                    "gender": "F",
                    "birthDate": "1978-04-25",
                    "cardNumber": "567890124"
                  },
                  {
                    "age": 57,
                    "gender": "M",
                    "birthDate": "1967-07-15",
                    "cardNumber": "678901235"
                  },
                  {
                    "age": 21,
                    "gender": "F",
                    "birthDate": "2003-03-01",
                    "cardNumber": "789012346"
                  },
                  {
                    "age": 50,
                    "gender": "M",
                    "birthDate": "1974-10-29",
                    "cardNumber": "890123457"
                  },
                  {
                    "age": 25,
                    "gender": "F",
                    "birthDate": "1999-08-07",
                    "cardNumber": "901234568"
                  },
                  {
                    "age": 39,
                    "gender": "M",
                    "birthDate": "1985-12-05",
                    "cardNumber": "102345679"
                  },
                  {
                    "age": 43,
                    "gender": "F",
                    "birthDate": "1981-06-17",
                    "cardNumber": "213456780"
                  },
                  {
                    "age": 68,
                    "gender": "M",
                    "birthDate": "1956-07-28",
                    "cardNumber": "324567891"
                  },
                  {
                    "age": 59,
                    "gender": "F",
                    "birthDate": "1965-09-09",
                    "cardNumber": "435678902"
                  },
                  {
                    "age": 53,
                    "gender": "M",
                    "birthDate": "1971-03-13",
                    "cardNumber": "546789013"
                  },
                  {
                    "age": 28,
                    "gender": "F",
                    "birthDate": "1996-04-04",
                    "cardNumber": "657890124"
                  },
                  {
                    "age": 74,
                    "gender": "M",
                    "birthDate": "1950-02-14",
                    "cardNumber": "768901235"
                  },
                  {
                    "age": 38,
                    "gender": "F",
                    "birthDate": "1986-10-25",
                    "cardNumber": "879012346"
                  },
                  {
                    "age": 66,
                    "gender": "M",
                    "birthDate": "1958-06-21",
                    "cardNumber": "980123457"
                  },
                  {
                    "age": 32,
                    "gender": "F",
                    "birthDate": "1992-09-18",
                    "cardNumber": "123456791"
                  },
                  {
                    "age": 48,
                    "gender": "M",
                    "birthDate": "1976-01-11",
                    "cardNumber": "234567892"
                  },
                  {
                    "age": 45,
                    "gender": "F",
                    "birthDate": "1979-04-04",
                    "cardNumber": "345678903"
                  },
                  {
                    "age": 57,
                    "gender": "M",
                    "birthDate": "1967-03-28",
                    "cardNumber": "456789014"
                  },
                  {
                    "age": 26,
                    "gender": "F",
                    "birthDate": "1998-05-12",
                    "cardNumber": "567890125"
                  },
                  {
                    "age": 41,
                    "gender": "M",
                    "birthDate": "1983-11-22",
                    "cardNumber": "678901236"
                  },
                  {
                    "age": 55,
                    "gender": "F",
                    "birthDate": "1969-12-19",
                    "cardNumber": "789012347"
                  },
                  {
                    "age": 30,
                    "gender": "M",
                    "birthDate": "1994-08-06",
                    "cardNumber": "890123458"
                  },
                  {
                    "age": 24,
                    "gender": "F",
                    "birthDate": "2000-10-02",
                    "cardNumber": "901234569"
                  },
                  {
                    "age": 49,
                    "gender": "M",
                    "birthDate": "1975-02-07",
                    "cardNumber": "102345680"
                  },
                  {
                    "age": 65,
                    "gender": "F",
                    "birthDate": "1959-07-26",
                    "cardNumber": "213456791"
                  },
                  {
                    "age": 33,
                    "gender": "M",
                    "birthDate": "1991-11-15",
                    "cardNumber": "324567892"
                  },
                  {
                    "age": 40,
                    "gender": "F",
                    "birthDate": "1984-12-30",
                    "cardNumber": "435678903"
                  },
                  {
                    "age": 56,
                    "gender": "M",
                    "birthDate": "1968-04-09",
                    "cardNumber": "546789014"
                  },
                  {
                    "age": 21,
                    "gender": "F",
                    "birthDate": "2003-01-21",
                    "cardNumber": "657890125"
                  },
                  {
                    "age": 31,
                    "gender": "M",
                    "birthDate": "1993-09-05",
                    "cardNumber": "768901236"
                  },
                  {
                    "age": 47,
                    "gender": "F",
                    "birthDate": "1977-08-19",
                    "cardNumber": "879012347"
                  },
                  {
                    "age": 61,
                    "gender": "M",
                    "birthDate": "1963-03-07",
                    "cardNumber": "980123458"
                  },
                  {
                    "age": 25,
                    "gender": "F",
                    "birthDate": "1999-02-14",
                    "cardNumber": "123456792"
                  },
                  {
                    "age": 42,
                    "gender": "M",
                    "birthDate": "1982-11-13",
                    "cardNumber": "234567893"
                  },
                  {
                    "age": 38,
                    "gender": "F",
                    "birthDate": "1986-07-22",
                    "cardNumber": "345678904"
                  },
                  {
                    "age": 29,
                    "gender": "M",
                    "birthDate": "1995-09-29",
                    "cardNumber": "456789015"
                  },
                  {
                    "age": 59,
                    "gender": "F",
                    "birthDate": "1965-05-05",
                    "cardNumber": "567890126"
                  },
                  {
                    "age": 62,
                    "gender": "M",
                    "birthDate": "1962-12-25",
                    "cardNumber": "678901237"
                  },
                  {
                    "age": 71,
                    "gender": "F",
                    "birthDate": "1953-08-01",
                    "cardNumber": "789012348"
                  },
                  {
                    "age": 34,
                    "gender": "M",
                    "birthDate": "1990-05-17",
                    "cardNumber": "890123459"
                  },
                  {
                    "age": 60,
                    "gender": "F",
                    "birthDate": "1964-09-20",
                    "cardNumber": "901234570"
                  },
                  {
                    "age": 26,
                    "gender": "M",
                    "birthDate": "1998-04-10",
                    "cardNumber": "102345681"
                  },
                  {
                    "age": 52,
                    "gender": "F",
                    "birthDate": "1972-02-18",
                    "cardNumber": "213456792"
                  },
                  {
                    "age": 45,
                    "gender": "M",
                    "birthDate": "1979-03-15",
                    "cardNumber": "324567893"
                  },
                  {
                    "age": 23,
                    "gender": "F",
                    "birthDate": "2001-12-31",
                    "cardNumber": "435678904"
                  },
                  {
                    "age": 47,
                    "gender": "M",
                    "birthDate": "1977-11-11",
                    "cardNumber": "546789015"
                  },
                  {
                    "age": 33,
                    "gender": "F",
                    "birthDate": "1991-08-21",
                    "cardNumber": "657890126"
                  },
                  {
                    "age": 39,
                    "gender": "M",
                    "birthDate": "1985-06-10",
                    "cardNumber": "768901237"
                  },
                  {
                    "age": 54,
                    "gender": "F",
                    "birthDate": "1970-10-05",
                    "cardNumber": "879012348"
                  },
                  {
                    "age": 48,
                    "gender": "M",
                    "birthDate": "1976-07-13",
                    "cardNumber": "980123459"
                  },
                  {
                    "age": 29,
                    "gender": "F",
                    "birthDate": "1995-03-21",
                    "cardNumber": "123456793"
                  }
                ]""";


        String actual = personalDataService.readPersonalDataFileContent()
                .replaceAll("\\r\\n|\\r|\\n", "\n").trim();

        Assertions.assertEquals(expected, actual);
    }
}