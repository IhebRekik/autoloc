package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entitys.Reservation;

import java.util.List;

public interface IReservationService {

    Reservation add(Reservation reservation);

    Reservation update(Reservation reservation);

    Reservation retrieveById(Long id);

    List<Reservation> retrieveAll();

    void delete(Long id);
}
