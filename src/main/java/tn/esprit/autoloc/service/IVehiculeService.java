package tn.esprit.autoloc.service;

import jakarta.transaction.Transactional;
import tn.esprit.autoloc.Entitys.Vehicule;

import java.util.List;

public interface IVehiculeService {

    Vehicule add(Vehicule vehicule);

    Vehicule update(Vehicule vehicule);

    Vehicule retrieveById(Long id);

    List<Vehicule> retrieveAll();

    void delete(Long id);

    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    @Transactional
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    @Transactional
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}
