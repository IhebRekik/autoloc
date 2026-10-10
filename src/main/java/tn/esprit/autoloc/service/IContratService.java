package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entitys.Contrat;

import java.util.List;

public interface IContratService {

    Contrat add(Contrat contrat);

    Contrat update(Contrat contrat);

    Contrat retrieveById(Long id);

    List<Contrat> retrieveAll();

    void delete(Long id);
}
