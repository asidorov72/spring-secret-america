package softuni.exam.service.impl;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.stereotype.Service;
import softuni.exam.models.dto.ImportAttractionDTO;
import softuni.exam.models.entity.Attraction;
import softuni.exam.models.entity.Country;
import softuni.exam.repository.AttractionRepository;
import softuni.exam.repository.CountryRepository;
import softuni.exam.service.AttractionService;
import softuni.exam.service.ReaderUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AttractionServiceImpl implements AttractionService {
    private final AttractionRepository attractionRepository;
    private final CountryRepository countryRepository;
    private final Gson gson;

    public AttractionServiceImpl(
            AttractionRepository attractionRepository,
            CountryRepository countryRepository
    ) {
        this.attractionRepository = attractionRepository;
        this.countryRepository = countryRepository;

        this.gson = new GsonBuilder().create();
    }

    @Override
    public boolean areImported() {
        return this.attractionRepository.count() > 0;
    }

    @Override
    public String readAttractionsFileContent() throws IOException {
        return ReaderUtil.readFileContents("attractions.json");
    }

    @Override
    public String importAttractions() throws IOException {
        // read file
        String fileContent = this.readAttractionsFileContent();

        // parse to dto
        ImportAttractionDTO[] importDtos = this.gson.fromJson(fileContent, ImportAttractionDTO[].class);

        List<String> result = new ArrayList<>();
        for (ImportAttractionDTO dto : importDtos) {
            // validate
            boolean isValid = validate(dto);

            if (!isValid) {
                result.add("Invalid attraction");
                continue;
            }

            // map to real entity
            Attraction attraction = mapToEntity(dto);

            // save
            this.attractionRepository.save(attraction);
            result.add("Successfully imported attraction " + attraction.getName());
        }

        return String.join("\n", result);
    }

    @Override
    public String exportAttractions() {
        List<Attraction> attractions =
            this.attractionRepository
                    .findByElevationGreaterThanEqualAndTypeInOrderByNameAscCountryNameAsc(
                300, List.of("historical site", "archaeological site"));


        return attractions
            .stream()
            .map(Attraction::toString)
            .collect(Collectors.joining("\n"));
    }

    private boolean validate(ImportAttractionDTO dto) {
        if (dto.getDescription() == null ||
                dto.getType() == null ||
                dto.getName() == null ||
                dto.getElevation() == null) {
            return false;
        }

        if (dto.getDescription().length() < 10 || dto.getDescription().length() > 100) {
            return false;
        }

        if (dto.getElevation() < 0) {
            return false;
        }

        if (dto.getName().length() < 5 || dto.getName().length() > 40) {
            return false;
        }

        if (dto.getType().length() < 3 || dto.getType().length() > 30) {
            return false;
        }

        Optional<Country> country = this.countryRepository.findById(dto.getCountry());

        if (country.isEmpty()) {
            return false;
        }

        int count = this.attractionRepository.countByName(dto.getName());

        return count == 0;
    }

    private Attraction mapToEntity(ImportAttractionDTO dto) {
        Attraction attraction = new Attraction();

        Optional<Country> country = this.countryRepository.findById(dto.getCountry());

        attraction.setName(dto.getName());
        attraction.setDescription(dto.getDescription());
        attraction.setType(dto.getType());
        attraction.setElevation(dto.getElevation());
        attraction.setCountry(country.get());

        return attraction;
    }
}
