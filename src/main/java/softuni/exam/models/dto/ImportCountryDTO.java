package softuni.exam.models.dto;

public class ImportCountryDTO {
    private String name;
    private Double area;

    public ImportCountryDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }
}
