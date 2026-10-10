package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entitys.Paiement;

import java.util.List;

public interface IPaiementService {

    Paiement add(Paiement paiement);

    Paiement update(Paiement paiement);

    Paiement retrieveById(Long id);

    List<Paiement> retrieveAll();

    void delete(Long id);
}
