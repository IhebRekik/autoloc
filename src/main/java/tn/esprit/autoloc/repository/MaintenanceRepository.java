package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.data.repository.Repository;
import tn.esprit.autoloc.Entitys.Maintenance;

public interface MaintenanceRepository extends JpaRepositoryImplementation<Maintenance, Long> {
}
