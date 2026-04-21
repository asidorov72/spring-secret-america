package softuni.exam.service.impl;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.stereotype.Service;
import softuni.exam.models.dto.ImportCountryDTO;
import softuni.exam.models.entity.Country;
import softuni.exam.repository.CountryRepository;
import softuni.exam.service.CountryService;
import softuni.exam.service.ReaderUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CountryServiceImpl implements CountryService {
    private final CountryRepository countryRepository;
    private final Gson gson;

    public CountryServiceImpl(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;

        this.gson = new GsonBuilder()
                .create();
    }

    @Override
    public boolean areImported() {
        return countryRepository.count() > 0;
    }

    @Override
    public String readCountryFileContent() throws IOException {
        return ReaderUtil.readFileContents("countries.json");
    }

    @Override
    public String importCountries() throws IOException {
        String fileContent = this.readCountryFileContent();

        ImportCountryDTO[] importDtos = this.gson.fromJson(fileContent, ImportCountryDTO[].class);

        List<String> result = new ArrayList<>();
        for (ImportCountryDTO dto : importDtos) {
            boolean isValid = validate(dto);

            if (!isValid) {
                result.add("Invalid country");
                continue;
            }

            Country country = mapToEntity(dto);
            this.countryRepository.save(country);
            result.add("Successfully imported country " + country.getName());
        }

        return String.join("\n", result);
    }

    private boolean validate(ImportCountryDTO dto) {
        if (dto.getArea() != null && dto.getArea() <= 0) {
            return false;
        }

        if (dto.getName().length() < 3 || dto.getName().length() > 40) {
            return false;
        }

        int count = this.countryRepository.countByName(dto.getName());

        return count == 0;
    }

    private Country mapToEntity(ImportCountryDTO dto) {
        Country country = new Country();

        country.setName(dto.getName());
        country.setArea(dto.getArea());

        return country;
    }
}
