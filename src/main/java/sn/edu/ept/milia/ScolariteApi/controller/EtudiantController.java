package sn.edu.ept.milia.ScolariteApi.controller;


import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.edu.ept.milia.ScolariteApi.EtudiantService;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;


@RequiredArgsConstructor
@RestController
@RequestMapping("etudiants")

public class EtudiantController {

    private final EtudiantService etudiantService;
    private final EtudiantRepository etudiantRepository;

    @Operation(
            summary = "Liste les etudiants",
            description = "Retourne la liste de tous les etudiants"
    )
    @GetMapping
    public List<Etudiant> getAll(){
        return etudiantService.getAllEtudiants();
    }

    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Long id){
        Optional<Etudiant> res=etudiantService.findById(id);
        if(res.isPresent()){
            Etudiant etudiant=res.get();
            return etudiant;
        }
        return null;
    }
    @PostMapping
    public void createEtudiant(@RequestBody Etudiant e){
        etudiantService.create(e);
    }

    @PutMapping
    public void modifEtudiant(@RequestBody Etudiant e){
        etudiantService.update(e);
    }
}
