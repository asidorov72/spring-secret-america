package softuni.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import softuni.exam.models.entity.Attraction;

import java.util.List;

@Repository
public interface AttractionRepository extends JpaRepository<Attraction, Long> {
    int countByName(String name);

    List<Attraction> findByElevationGreaterThanEqualAndTypeInOrderByNameAscCountryNameAsc(int elevation, List<String> types);
}
