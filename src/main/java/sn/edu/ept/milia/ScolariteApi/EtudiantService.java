package sn.edu.ept.milia.ScolariteApi;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class EtudiantService {
    private final EtudiantRepository etudiantRepository;

    public List<Etudiant> getAllEtudiants(){
        return etudiantRepository.findAll();

    }

    public Optional<Etudiant> findById(Long id){
        return etudiantRepository.findById(id);
    }

    public Etudiant create(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    public void update(Etudiant e){
        etudiantRepository.save(e);
    }
}
