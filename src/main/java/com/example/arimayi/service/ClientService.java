package com.example.arimayi.service;

import com.example.arimayi.entities.Client;

import java.util.List;

public interface ClientService {
    Client creerClient(Client client);
    List<Client> listeClients();
    Client detailClient(Long id);
    boolean clientExist(Long id);


}
