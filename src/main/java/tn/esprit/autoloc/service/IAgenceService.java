package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entitys.Agence;

import java.util.List;

public interface IAgenceService {

    Agence add(Agence agence);

    Agence update(Agence agence);

    Agence retrieveById(Long id);

    List<Agence> retrieveAll();

    void delete(Long id);
}
