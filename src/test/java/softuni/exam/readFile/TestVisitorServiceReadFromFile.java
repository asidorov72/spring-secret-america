package softuni.exam.readFile;
//TestVisitorServiceReadFromFile

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import softuni.exam.service.impl.VisitorServiceImpl;

import java.io.IOException;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
public class TestVisitorServiceReadFromFile {

    @Autowired
    private VisitorServiceImpl visitorService;

    @Test
    void readVisitorsFromFile() throws IOException {
        String expected = """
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
                  },
                  {
                    "firstName": "Emma",
                    "lastName": "Johnson",
                    "attractionId": 12,
                    "countryId": 51,
                    "personalDataId": 62
                  },
                  {
                    "firstName": "James",
                    "lastName": "Williams",
                    "attractionId": 29,
                    "countryId": 87,
                    "personalDataId": 3
                  },
                  {
                    "firstName": "James",
                    "lastName": "Williams",
                    "attractionId": 30,
                    "countryId": 188,
                    "personalDataId": 69
                  },
                  {
                    "firstName": "Sophia",
                    "lastName": "Brown",
                    "attractionId": 45,
                    "countryId": 76,
                    "personalDataId": 72
                  },
                  {
                    "firstName": "Michael",
                    "lastName": "Jones",
                    "attractionId": 21,
                    "countryId": 18,
                    "personalDataId": 71
                  },
                  {
                    "firstName": "Isabella",
                    "lastName": "Garcia",
                    "attractionId": 2,
                    "countryId": 123,
                    "personalDataId": 70
                  },
                  {
                    "firstName": "William",
                    "lastName": "Miller",
                    "attractionId": 17,
                    "countryId": 94,
                    "personalDataId": 51
                  },
                  {
                    "firstName": "Olivia",
                    "lastName": "Davis",
                    "attractionId": 9,
                    "countryId": 11,
                    "personalDataId": 50
                  },
                  {
                    "firstName": "David",
                    "lastName": "Martinez",
                    "attractionId": 36,
                    "countryId": 172,
                    "personalDataId": 53
                  },
                  {
                    "firstName": "Emily",
                    "lastName": "Lopez",
                    "attractionId": 44,
                    "countryId": 64,
                    "personalDataId": 52
                  },
                  {
                    "firstName": "Christopher",
                    "lastName": "Rodriguez",
                    "attractionId": 19,
                    "countryId": 27,
                    "personalDataId": 65
                  },
                  {
                    "firstName": "Abigail",
                    "lastName": "Hernandez",
                    "attractionId": 11,
                    "countryId": 32,
                    "personalDataId": 54
                  },
                  {
                    "firstName": "Matthew",
                    "lastName": "Wilson",
                    "attractionId": 33,
                    "countryId": 119,
                    "personalDataId": 55
                  },
                  {
                    "firstName": "Madison",
                    "lastName": "Gonzalez",
                    "attractionId": 6,
                    "countryId": 53,
                    "personalDataId": 56
                  },
                  {
                    "firstName": "Daniel",
                    "lastName": "Anderson",
                    "attractionId": 48,
                    "countryId": 177,
                    "personalDataId": 59
                  },
                  {
                    "firstName": "Ava",
                    "lastName": "Thomas",
                    "attractionId": 40,
                    "countryId": 79,
                    "personalDataId": 58
                  },
                  {
                    "firstName": "Anthony",
                    "lastName": "Taylor",
                    "attractionId": 26,
                    "countryId": 34,
                    "personalDataId": 57
                  },
                  {
                    "firstName": "Mia",
                    "lastName": "Moore",
                    "attractionId": 18,
                    "countryId": 56,
                    "personalDataId": 2
                  },
                  {
                    "firstName": "Joshua",
                    "lastName": "Jackson",
                    "attractionId": 31,
                    "countryId": 108,
                    "personalDataId": 1
                  },
                  {
                    "firstName": "Charlotte",
                    "lastName": "Martin",
                    "attractionId": 47,
                    "countryId": 96,
                    "personalDataId": 4
                  },
                  {
                    "firstName": "Andrew",
                    "lastName": "Lee",
                    "attractionId": 13,
                    "countryId": 105,
                    "personalDataId": 47
                  },
                  {
                    "firstName": "Amelia",
                    "lastName": "Perez",
                    "attractionId": 37,
                    "countryId": 21,
                    "personalDataId": 22
                  },
                  {
                    "firstName": "Joseph",
                    "lastName": "Thompson",
                    "attractionId": 4,
                    "countryId": 180,
                    "personalDataId": 10
                  },
                  {
                    "firstName": "Evelyn",
                    "lastName": "White",
                    "attractionId": 15,
                    "countryId": 68,
                    "personalDataId": 8
                  },
                  {
                    "firstName": "Samuel",
                    "lastName": "Harris",
                    "attractionId": 25,
                    "countryId": 115,
                    "personalDataId": 9
                  },
                  {
                    "firstName": "Sofia",
                    "lastName": "Sanchez",
                    "attractionId": 14,
                    "countryId": 49,
                    "personalDataId": 7
                  },
                  {
                    "firstName": "Benjamin",
                    "lastName": "Clark",
                    "attractionId": 38,
                    "countryId": 166,
                    "personalDataId": 5
                  },
                  {
                    "firstName": "Grace",
                    "lastName": "Ramirez",
                    "attractionId": 16,
                    "countryId": 134,
                    "personalDataId": 6
                  },
                  {
                    "firstName": "Alexander",
                    "lastName": "Lewis",
                    "attractionId": 46,
                    "countryId": 71,
                    "personalDataId": 49
                  },
                  {
                    "firstName": "Elizabeth",
                    "lastName": "Robinson",
                    "attractionId": 28,
                    "countryId": 41,
                    "personalDataId": 12
                  },
                  {
                    "firstName": "Logan",
                    "lastName": "Walker",
                    "attractionId": 22,
                    "countryId": 158,
                    "personalDataId": 45
                  },
                  {
                    "firstName": "Lily",
                    "lastName": "Young",
                    "attractionId": 35,
                    "countryId": 52,
                    "personalDataId": 32
                  },
                  {
                    "firstName": "Henry",
                    "lastName": "King",
                    "attractionId": 43,
                    "countryId": 87,
                    "personalDataId": 21
                  },
                  {
                    "firstName": "Ella",
                    "lastName": "Scott",
                    "attractionId": 8,
                    "countryId": 136,
                    "personalDataId": 20
                  },
                  {
                    "firstName": "Ryan",
                    "lastName": "Green",
                    "attractionId": 27,
                    "countryId": 74,
                    "personalDataId": 29
                  },
                  {
                    "firstName": "Victoria",
                    "lastName": "Baker",
                    "attractionId": 10,
                    "countryId": 123,
                    "personalDataId": 38
                  },
                  {
                    "firstName": "Elijah",
                    "lastName": "Adams",
                    "attractionId": 24,
                    "countryId": 170,
                    "personalDataId": 23
                  },
                  {
                    "firstName": "Scarlett",
                    "lastName": "Nelson",
                    "attractionId": 7,
                    "countryId": 29,
                    "personalDataId": 24
                  },
                  {
                    "firstName": "Gabriel",
                    "lastName": "Hill",
                    "attractionId": 20,
                    "countryId": 182,
                    "personalDataId": 27
                  },
                  {
                    "firstName": "Zoe",
                    "lastName": "Carter",
                    "attractionId": 5,
                    "countryId": 42,
                    "personalDataId": 28
                  },
                  {
                    "firstName": "Jackson",
                    "lastName": "Mitchell",
                    "attractionId": 42,
                    "countryId": 63,
                    "personalDataId": 25
                  },
                  {
                    "firstName": "Penelope",
                    "lastName": "Perez",
                    "attractionId": 50,
                    "countryId": 91,
                    "personalDataId": 26
                  },
                  {
                    "firstName": "Lucas",
                    "lastName": "Roberts",
                    "attractionId": 30,
                    "countryId": 159,
                    "personalDataId": 31
                  },
                  {
                    "firstName": "Chloe",
                    "lastName": "Turner",
                    "attractionId": 41,
                    "countryId": 114,
                    "personalDataId": 30
                  },
                  {
                    "firstName": "Jack",
                    "lastName": "Phillips",
                    "attractionId": 3,
                    "countryId": 65,
                    "personalDataId": 33
                  },
                  {
                    "firstName": "Harper",
                    "lastName": "Campbell",
                    "attractionId": 23,
                    "countryId": 138,
                    "personalDataId": 35
                  },
                  {
                    "firstName": "Owen",
                    "lastName": "Parker",
                    "attractionId": 32,
                    "countryId": 120,
                    "personalDataId": 37
                  },
                  {
                    "firstName": "Lillian",
                    "lastName": "Evans",
                    "attractionId": 49,
                    "countryId": 89,
                    "personalDataId": 36
                  },
                  {
                    "firstName": "Thomas",
                    "lastName": "Edwards",
                    "attractionId": 1,
                    "countryId": 44,
                    "personalDataId": 39
                  },
                  {
                    "firstName": "Hannah",
                    "lastName": "Collins",
                    "attractionId": 39,
                    "countryId": 152,
                    "personalDataId": 34
                  }
                ]""";


        String actual = visitorService.readVisitorsFileContent()
                .replaceAll("\\r\\n|\\r|\\n", "\n").trim();

        Assertions.assertEquals(expected, actual);
    }
}