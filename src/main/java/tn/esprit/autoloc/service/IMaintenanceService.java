package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entitys.Maintenance;

import java.util.List;

public interface IMaintenanceService {

    Maintenance add(Maintenance maintenance);

    Maintenance update(Maintenance maintenance);

    Maintenance retrieveById(Long id);

    List<Maintenance> retrieveAll();

    void delete(Long id);
}
