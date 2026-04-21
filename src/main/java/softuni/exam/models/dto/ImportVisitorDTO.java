package softuni.exam.models.dto;

public class ImportVisitorDTO {
    private String firstName;
    private String lastName;
    private long attractionId;
    private long countryId;
    private long personalDataId;

    public ImportVisitorDTO() {
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public long getAttractionId() {
        return attractionId;
    }

    public void setAttractionId(long attractionId) {
        this.attractionId = attractionId;
    }

    public long getCountryId() {
        return countryId;
    }

    public void setCountryId(long countryId) {
        this.countryId = countryId;
    }

    public long getPersonalDataId() {
        return personalDataId;
    }

    public void setPersonalDataId(long personalDataId) {
        this.personalDataId = personalDataId;
    }
}
