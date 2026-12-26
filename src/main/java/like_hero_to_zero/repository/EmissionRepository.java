package like_hero_to_zero.repository;

import like_hero_to_zero.model.Emission;
import like_hero_to_zero.model.Land;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EmissionRepository extends JpaRepository<Emission, Long> {

    // Holt automatisch den aktuellsten (höchstes Jahr) CO2-Wert eines Landes
    Optional<Emission> findFirstByLandOrderByJahrDesc(Land land);

    // Holt alle Werte eines Landes absteigend nach Jahr (für das Backend)
    List<Emission> findByLandOrderByJahrDesc(Land land);

    // Prüft, ob für ein Land und Jahr schon ein Wert existiert (zum Korrigieren)
    Optional<Emission> findByLandAndJahr(Land land, Integer jahr);
}