package sn.edu.ept.milia.ScolariteApi.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.entities.Genre;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.text.Normalizer;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Random;

@Slf4j
@Order(Integer.MAX_VALUE)
@Profile({"dev", "test"})
@Component
@RequiredArgsConstructor
public class InitEtudiant implements CommandLineRunner {

    private static final Random RANDOM = new Random();
    private static final String PASSWORD_CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    @Value("${tests.nbEtudiants:100}")
    private int nbEtudiantsToCreate;

    @Value("${tests.tauxHomme:0.45}")
    private double tauxHomme;

    @Value("${tests.tauxSenegalais:0.97}")
    private double tauxSenegalais;

    private final EtudiantRepository etudiantRepository;

    @Override
    public void run(String... args) {
        long nbEtudiants = etudiantRepository.count();
        log.info("Nombre d'étudiants déjà en base : {}", nbEtudiants);

        if (nbEtudiants != 0) {
            log.warn("La base contient déjà des étudiants : initialisation ignorée.");
            return;
        }

        log.info("Création de {} étudiants...", nbEtudiantsToCreate);
        for (int i = 0; i < nbEtudiantsToCreate; i++) {
            Etudiant etudiant = generateEtudiant();
            etudiantRepository.save(etudiant);
            log.info("Étudiant généré : {}", etudiant);
        }
    }

    private Etudiant generateEtudiant() {
        Etudiant e = new Etudiant();

        String[] nomsTab;
        String[] prenomsTab;
        Genre genre;

        if (RANDOM.nextDouble() < tauxSenegalais) {
            e.setIsSenegalais(true);
            nomsTab = DataGenUtils.NOMS_SN;
            if (RANDOM.nextDouble() < tauxHomme) {
                prenomsTab = DataGenUtils.PRENOM_H_SN;
                genre = Genre.Masculin;
            } else {
                prenomsTab = DataGenUtils.PRENOMS_F_SN;
                genre = Genre.Feminin;
            }
        } else {
            e.setIsSenegalais(false);
            nomsTab = DataGenUtils.NOMS_AFR;
            if (RANDOM.nextDouble() < tauxHomme) {
                prenomsTab = DataGenUtils.PRENOMS_H_AFR;
                genre = Genre.Masculin;
            } else {
                prenomsTab = DataGenUtils.PRENOMS_F_AFR;
                genre = Genre.Feminin;
            }
        }

        String prenom = randomValue(prenomsTab);
        String nom = randomValue(nomsTab);

        e.setPrenom(prenom);
        e.setNom(nom);
        e.setGenre(genre);
        e.setDateNaissance(randomBirthDate());
        e.setEmail(generateUniqueEmail(prenom, nom));
        e.setPassword(generatePassword(5));

        return e;
    }

    // Date comprise entre 22 et 35 ans, bornes incluses.
    private LocalDate randomBirthDate() {
        LocalDate today = LocalDate.now();
        LocalDate earliest = today.minusYears(35);
        LocalDate latest = today.minusYears(22);
        long minDay = earliest.toEpochDay();
        long maxDay = latest.toEpochDay();
        return LocalDate.ofEpochDay(minDay + RANDOM.nextLong(maxDay - minDay + 1));
    }

    // Exemple : Abdoulaye Fall -> afall1@ept.edu.sn
    private String generateUniqueEmail(String prenom, String nom) {
        String firstName = normalize(prenom).replaceAll("[^a-z]", "");
        String lastName = normalize(nom).replaceAll("[^a-z]", "");

        String prefix = (firstName.isEmpty() ? "e" : firstName.substring(0, 1))
                + (lastName.isEmpty() ? "etudiant" : lastName);

        int suffix = 1;
        String email;
        do {
            email = prefix + suffix++ + "@ept.edu.sn";
        } while (etudiantRepository.existsByEmail(email));

        return email;
    }

    private String normalize(String value) {
        return Normalizer.normalize(value, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z]", "");
    }

    private String generatePassword(int length) {
        StringBuilder password = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            password.append(PASSWORD_CHARACTERS.charAt(
                    RANDOM.nextInt(PASSWORD_CHARACTERS.length())));
        }
        return password.toString();
    }

    private String randomValue(String[] values) {
        return values[RANDOM.nextInt(values.length)];
    }
}
