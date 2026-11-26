package tn.esprit.Charfi_Imen_4Actuariat.service.implementation;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.Charfi_Imen_4Actuariat.entities.Agence;
import tn.esprit.Charfi_Imen_4Actuariat.entities.Employe;
import tn.esprit.Charfi_Imen_4Actuariat.repository.AgenceRepository;
import tn.esprit.Charfi_Imen_4Actuariat.repository.EmployeRepository;
import tn.esprit.Charfi_Imen_4Actuariat.service.interfaces.IEmployeService;
import java.util.HashSet;
import java.util.Set;

@Service
public class EmployeServiceImpl implements IEmployeService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;

    public EmployeServiceImpl(EmployeRepository employeRepository, AgenceRepository agenceRepository) {
        this.employeRepository = employeRepository;
        this.agenceRepository = agenceRepository;
    }

    @Override
    public Employe addEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public Employe updateEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public void deleteEmploye(Long id) {
        employeRepository.deleteById(id);
    }

    @Override
    public Employe retrieveEmploye(Long id) {
        return employeRepository.findById(id).orElse(null);
    }

    @Override
    public Set<Employe> retrieveAllEmployes() {
        return new HashSet<>(employeRepository.findAll());
    }

    // Scénario 1 : mutation d'un agent -> d'abord désaffecter
    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye).orElse(null);
        if (employe == null) return null;
        employe.setAgence(null);              // Employe = côté propriétaire
        return employeRepository.save(employe);
    }

    // Scénario 1 : puis affecter à la nouvelle agence (Tunis)
    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye).orElse(null);
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        if (employe == null || agence == null) return null;
        employe.setAgence(agence);            // affectation sur le côté propriétaire
        return employeRepository.save(employe);
    }
}