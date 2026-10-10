package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.data.repository.Repository;
import tn.esprit.autoloc.Entitys.Client;

public interface ClientRepository extends JpaRepositoryImplementation<Client, Long> {
}
