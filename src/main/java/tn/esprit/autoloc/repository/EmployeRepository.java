package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import tn.esprit.autoloc.Entitys.Employe;

public interface EmployeRepository extends JpaRepositoryImplementation<Employe, Long> {
}
