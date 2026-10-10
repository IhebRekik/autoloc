package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entitys.Employe;

import java.util.List;

public interface IEmployeService {

    Employe add(Employe employe);

    Employe update(Employe employe);

    Employe retrieveById(Long id);

    List<Employe> retrieveAll();

    void delete(Long id);

    Employe affecterEmploye(Long idEmploye, Long idAgence);

    Employe desaffecterEmploye(Long idEmploye);
}
