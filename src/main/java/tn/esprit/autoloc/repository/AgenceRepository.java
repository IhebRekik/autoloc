package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.data.repository.Repository;
import tn.esprit.autoloc.Entitys.Agence;

public interface AgenceRepository extends JpaRepositoryImplementation<Agence, Long> {
}
