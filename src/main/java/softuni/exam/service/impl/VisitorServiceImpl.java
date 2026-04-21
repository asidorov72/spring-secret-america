package softuni.exam.service.impl;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;
import softuni.exam.models.dto.ImportVisitorDTO;
import softuni.exam.models.entity.Attraction;
import softuni.exam.models.entity.PersonalData;
import softuni.exam.models.entity.Visitor;
import softuni.exam.repository.AttractionRepository;
import softuni.exam.repository.CountryRepository;
import softuni.exam.repository.PersonalDataRepository;
import softuni.exam.repository.VisitorRepository;
import softuni.exam.service.ReaderUtil;
import softuni.exam.service.VisitorService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VisitorServiceImpl implements VisitorService {
    private final VisitorRepository visitorRepository;
    private final PersonalDataRepository personalDataRepository;
    private final CountryRepository countryRepository;
    private final AttractionRepository attractionRepository;
    private final Gson gson;

    public VisitorServiceImpl(
            VisitorRepository visitorRepository,
            PersonalDataRepository personalDataRepository,
            CountryRepository countryRepository,
            AttractionRepository attractionRepository
    ) {
        this.visitorRepository = visitorRepository;
        this.personalDataRepository = personalDataRepository;
        this.countryRepository = countryRepository;
        this.attractionRepository = attractionRepository;

        this.gson = new GsonBuilder().create();
    }

    @Override
    public boolean areImported() {
        return this.visitorRepository.count() > 0;
    }

    @Override
    public String readVisitorsFileContent() throws IOException {
        return ReaderUtil.readFileContents("visitors.json");
    }

    @Override
    public String importVisitors() throws IOException {
        String fileContent = this.readVisitorsFileContent();
        ImportVisitorDTO[] importDtos = this.gson.fromJson(fileContent, ImportVisitorDTO[].class);

        List<String> result = new ArrayList<>();
        for (ImportVisitorDTO dto : importDtos) {
            boolean isValid = validate(dto);

            if (!isValid) {
                result.add("Invalid visitor");
                continue;
            }

            Visitor visitor = mapToEntity(dto);
            this.visitorRepository.save(visitor);
            result.add("Successfully imported visitor " + visitor.getFirstName() + " " + visitor.getLastName());
        }

        return String.join("\n", result);
    }

    private boolean validate(ImportVisitorDTO dto) {
        if (dto.getFirstName() == null || dto.getLastName() == null) {
            return false;
        }

        if (dto.getFirstName().length() < 2 || dto.getFirstName().length() > 20) {
            return false;
        }

        if (dto.getLastName().length() < 2 || dto.getLastName().length() > 20) {
            return false;
        }

        int visitorNameCount = this.visitorRepository.countByFirstNameAndLastName(dto.getFirstName(), dto.getLastName());

        if (visitorNameCount > 0) {
            return false;
        }

        Optional<PersonalData> personalData = this.personalDataRepository.findById(dto.getPersonalDataId());

        if (personalData.isEmpty()) {
            return false;
        }

        Optional<Visitor> existingVisitor = this.visitorRepository.findByPersonalData(personalData.get());

        if (existingVisitor.isPresent()) {
            return false;
        }

        return true;
    }

    private Visitor mapToEntity(ImportVisitorDTO dto) {
        Visitor visitor = new Visitor();

        visitor.setFirstName(dto.getFirstName());
        visitor.setLastName(dto.getLastName());

        this.personalDataRepository.findById(dto.getPersonalDataId())
            .ifPresent(visitor::setPersonalData);

        this.countryRepository.findById(dto.getCountryId())
            .ifPresent(visitor::setCountry);

        Optional<Attraction> attraction = this.attractionRepository.findById(dto.getAttractionId());
        visitor.setAttraction(attraction.get());

        return visitor;
    }
}
