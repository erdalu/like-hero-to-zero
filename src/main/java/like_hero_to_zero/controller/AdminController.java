package like_hero_to_zero.controller;

import like_hero_to_zero.model.Emission;
import like_hero_to_zero.model.Land;
import like_hero_to_zero.repository.EmissionRepository;
import like_hero_to_zero.repository.LandRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final LandRepository landRepository;
    private final EmissionRepository emissionRepository;

    public AdminController(LandRepository landRepository, EmissionRepository emissionRepository) {
        this.landRepository = landRepository;
        this.emissionRepository = emissionRepository;
    }

    @GetMapping
    public String adminUebersicht(@RequestParam(required = false) String code, Model model) {
        List<Land> laender = landRepository.findAllByOrderByNameAsc();
        model.addAttribute("laender", laender);

        if (code != null && !code.isBlank()) {
            landRepository.findByCode(code).ifPresent(land -> {
                model.addAttribute("ausgewaehltesLand", land);
                model.addAttribute("emissionen", emissionRepository.findByLandOrderByJahrDesc(land));
            });
        }

        return "admin";
    }

    @PostMapping("/speichern")
    public String emissionSpeichern(@RequestParam String landCode,
                                    @RequestParam Integer jahr,
                                    @RequestParam Double co2InKt,
                                    RedirectAttributes redirectAttributes) {

        Optional<Land> landOpt = landRepository.findByCode(landCode);
        if (landOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("fehler", "Land wurde nicht gefunden.");
            return "redirect:/admin";
        }

        Land land = landOpt.get();
        Optional<Emission> bestehend = emissionRepository.findByLandAndJahr(land, jahr);

        if (bestehend.isPresent()) {
            // Bestehenden Datensatz korrigieren
            Emission emission = bestehend.get();
            emission.setCo2InKt(co2InKt);
            emissionRepository.save(emission);
            redirectAttributes.addFlashAttribute("meldung",
                    "Wert für " + land.getName() + " (" + jahr + ") wurde auf " + co2InKt + " kt korrigiert.");
        } else {
            // Neuen Datensatz anlegen
            emissionRepository.save(new Emission(jahr, co2InKt, land));
            redirectAttributes.addFlashAttribute("meldung",
                    "Neuer Wert für " + land.getName() + " (" + jahr + "): " + co2InKt + " kt gespeichert.");
        }

        return "redirect:/admin?code=" + landCode;
    }
}