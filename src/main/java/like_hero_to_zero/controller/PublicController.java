package like_hero_to_zero.controller;

import like_hero_to_zero.model.Emission;
import like_hero_to_zero.model.Land;
import like_hero_to_zero.repository.EmissionRepository;
import like_hero_to_zero.repository.LandRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class PublicController {

    private final LandRepository landRepository;
    private final EmissionRepository emissionRepository;

    public PublicController(LandRepository landRepository, EmissionRepository emissionRepository) {
        this.landRepository = landRepository;
        this.emissionRepository = emissionRepository;
    }

    @GetMapping("/")
    public String startseite(@RequestParam(required = false) String code, Model model) {
        List<Land> laender = landRepository.findAllByOrderByNameAsc();
        model.addAttribute("laender", laender);

        if (code != null && !code.isBlank()) {
            Optional<Land> ausgewaehltesLand = landRepository.findByCode(code);
            if (ausgewaehltesLand.isPresent()) {
                Land land = ausgewaehltesLand.get();
                Optional<Emission> neuesteEmission = emissionRepository.findFirstByLandOrderByJahrDesc(land);
                model.addAttribute("ausgewaehltesLand", land);
                model.addAttribute("neuesteEmission", neuesteEmission.orElse(null));
            }
        }

        return "index";
    }
}