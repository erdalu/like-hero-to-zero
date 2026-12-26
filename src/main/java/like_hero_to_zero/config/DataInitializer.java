package like_hero_to_zero.config;

import like_hero_to_zero.model.Emission;
import like_hero_to_zero.model.Land;
import like_hero_to_zero.repository.EmissionRepository;
import like_hero_to_zero.repository.LandRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final LandRepository landRepository;
    private final EmissionRepository emissionRepository;

    public DataInitializer(LandRepository landRepository, EmissionRepository emissionRepository) {
        this.landRepository = landRepository;
        this.emissionRepository = emissionRepository;
    }

    @Override
    public void run(String... args) {
        if (landRepository.count() > 0) {
            return;
        }

        Land de = landRepository.save(new Land("DEU", "Deutschland"));
        Land us = landRepository.save(new Land("USA", "Vereinigte Staaten"));
        Land cn = landRepository.save(new Land("CHN", "China"));
        Land in = landRepository.save(new Land("IND", "Indien"));
        Land br = landRepository.save(new Land("BRA", "Brasilien"));
        Land fr = landRepository.save(new Land("FRA", "Frankreich"));
        Land jp = landRepository.save(new Land("JPN", "Japan"));
        Land gb = landRepository.save(new Land("GBR", "Vereinigtes Königreich"));

        // Beispieldaten (CO2-Emissionen in kt, angelehnt an World-Bank-Datensatz)
        emissionRepository.save(new Emission(2018, 709540.0, de));
        emissionRepository.save(new Emission(2019, 657400.0, de));
        emissionRepository.save(new Emission(2020, 603350.0, de));

        emissionRepository.save(new Emission(2019, 4817720.0, us));
        emissionRepository.save(new Emission(2020, 4320530.0, us));

        emissionRepository.save(new Emission(2019, 10707220.0, cn));
        emissionRepository.save(new Emission(2020, 10944680.0, cn));

        emissionRepository.save(new Emission(2019, 2456300.0, in));
        emissionRepository.save(new Emission(2020, 2200840.0, in));

        emissionRepository.save(new Emission(2019, 434300.0, br));
        emissionRepository.save(new Emission(2020, 414140.0, br));

        emissionRepository.save(new Emission(2019, 300520.0, fr));
        emissionRepository.save(new Emission(2020, 267150.0, fr));

        emissionRepository.save(new Emission(2019, 1081570.0, jp));
        emissionRepository.save(new Emission(2020, 1014060.0, jp));

        emissionRepository.save(new Emission(2019, 348920.0, gb));
        emissionRepository.save(new Emission(2020, 308650.0, gb));
    }
}