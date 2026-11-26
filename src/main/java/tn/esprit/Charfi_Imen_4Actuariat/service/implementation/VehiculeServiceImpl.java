package tn.esprit.Charfi_Imen_4Actuariat.service.implementation;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.Charfi_Imen_4Actuariat.entities.Agence;
import tn.esprit.Charfi_Imen_4Actuariat.entities.Equipement;
import tn.esprit.Charfi_Imen_4Actuariat.entities.Vehicule;
import tn.esprit.Charfi_Imen_4Actuariat.repository.AgenceRepository;
import tn.esprit.Charfi_Imen_4Actuariat.repository.EquipementRepository;
import tn.esprit.Charfi_Imen_4Actuariat.repository.VehiculeRepository;
import tn.esprit.Charfi_Imen_4Actuariat.service.interfaces.IVehiculeService;
import java.util.HashSet;
import java.util.Set;

@Service
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    public VehiculeServiceImpl(VehiculeRepository vehiculeRepository,
                               AgenceRepository agenceRepository,
                               EquipementRepository equipementRepository) {
        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule retrieveVehicule(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Set<Vehicule> retrieveAllVehicules() {
        return new HashSet<>(vehiculeRepository.findAll());
    }

    // Scénario 2 : un véhicule neuf est rattaché à l'agence de Sfax
    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        if (vehicule == null || agence == null) return null;
        vehicule.setAgence(agence);           // Vehicule = côté propriétaire
        return vehiculeRepository.save(vehicule);
    }

    // Scénario 3 : installer un siège bébé sur le véhicule
    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);
        if (vehicule == null || equipement == null) return null;
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new HashSet<>());
        }
        vehicule.getEquipements().add(equipement);   // add() sur le côté propriétaire
        return vehiculeRepository.save(vehicule);
    }

    // Scénario 3 : retirer le siège bébé au retour
    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);
        if (vehicule == null || equipement == null) return null;
        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().remove(equipement); // remove() sur le côté propriétaire
        }
        return vehiculeRepository.save(vehicule);
    }
}