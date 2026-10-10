package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entitys.Equipement;

import java.util.List;

public interface IEquipementService {

    Equipement add(Equipement equipement);

    Equipement update(Equipement equipement);

    Equipement retrieveById(Long id);

    List<Equipement> retrieveAll();

    void delete(Long id);
}
