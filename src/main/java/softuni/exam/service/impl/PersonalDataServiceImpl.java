package softuni.exam.service.impl;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.stereotype.Service;
import softuni.exam.models.dto.ImportPersonalDataDTO;
import softuni.exam.models.entity.PersonalData;
import softuni.exam.repository.PersonalDataRepository;
import softuni.exam.service.PersonalDataService;
import softuni.exam.service.ReaderUtil;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

@Service
public class PersonalDataServiceImpl implements PersonalDataService {
    private static final int CARD_NUMBER_LENGTH = 9;

    private final PersonalDataRepository personalDataRepository;
    private final Gson gson;

    public PersonalDataServiceImpl(PersonalDataRepository personalDataRepository) {
        this.personalDataRepository = personalDataRepository;

        this.gson = new GsonBuilder().create();
    }

    @Override
    public boolean areImported() {
        return this.personalDataRepository.count() > 0;
    }

    @Override
    public String readPersonalDataFileContent() throws IOException {
        return ReaderUtil.readFileContents("personal_data.json");
    }

    @Override
    public String importPersonalData() throws IOException {
        String fileContent = this.readPersonalDataFileContent();
        ImportPersonalDataDTO[] importDtos = this.gson.fromJson(fileContent, ImportPersonalDataDTO[].class);

        List<String> result = new ArrayList<>();
        for (ImportPersonalDataDTO dto : importDtos) {
            boolean isValid = validate(dto);

            if (!isValid) {
                result.add("Invalid personal data");
                continue;
            }

            PersonalData personalData = mapToEntity(dto);
            this.personalDataRepository.save(personalData);
            result.add("Successfully imported personal data for visitor with card number " + personalData.getCardNumber());
        }

        return String.join("\n", result);
    }

    private boolean validate(ImportPersonalDataDTO dto) {
        if (dto.getAge() != null && (dto.getAge() < 1 || dto.getAge() > 100)) {
            return false;
        }

        if (dto.getBirthDate() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate imported;
            try {
                imported = LocalDate.parse(dto.getBirthDate(), formatter);
            } catch (DateTimeParseException ex) {
                return false;
            }

            if (!imported.isBefore(LocalDate.now())) {
                return false;
            }
        }

        if (dto.getCardNumber() == null || dto.getCardNumber().length() != CARD_NUMBER_LENGTH) {
            return false;
        }

        if (dto.getGender() != null && !dto.getGender().equals("M") && !dto.getGender().equals("F")) {
            return false;
        }

        int count = this.personalDataRepository.countByCardNumber(dto.getCardNumber());

        return count == 0;
    }

    private PersonalData mapToEntity(ImportPersonalDataDTO dto) {
        PersonalData personalData = new PersonalData();

        personalData.setCardNumber(dto.getCardNumber());
        personalData.setAge(dto.getAge());
        personalData.setGender(dto.getGender());
        personalData.setBirthDate(LocalDate.parse(dto.getBirthDate()));

        return personalData;
    }
}
