package like_hero_to_zero.repository;

import like_hero_to_zero.model.Land;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LandRepository extends JpaRepository<Land, Long> {

    List<Land> findAllByOrderByNameAsc();

    Optional<Land> findByCode(String code);
}