package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.data.repository.Repository;
import tn.esprit.autoloc.Entitys.Equipement;

public interface EquipementRepository extends JpaRepositoryImplementation<Equipement, Long> {
}
