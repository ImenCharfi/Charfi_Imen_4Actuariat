package tn.esprit.Charfi_Imen_4Actuariat.service.interfaces;

import tn.esprit.Charfi_Imen_4Actuariat.entities.Vehicule;
import java.util.Set;

public interface IVehiculeService {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    Vehicule retrieveVehicule(Long id);
    Set<Vehicule> retrieveAllVehicules();

    // Affectation ManyToOne
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    // Affectation / Désaffectation ManyToMany
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}