package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entitys.Client;

import java.util.List;

public interface IClientService {

    Client add(Client client);

    Client update(Client client);

    Client retrieveById(Long id);

    List<Client> retrieveAll();

    void delete(Long id);
}
