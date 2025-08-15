package com.example.arimayi.service;

import com.example.arimayi.entities.Client;
import com.example.arimayi.repositories.ClientRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Transactional
@AllArgsConstructor
public class ClientServiceImp implements ClientService{
    private ClientRepository clientRepository;
    @Override
    public Client creerClient(Client client) {
        return clientRepository.save(client
        ) ;
    }

    @Override
    public List<Client> listeClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client detailClient(Long id) {
        return clientRepository.findById(id).get();
    }

    @Override
    public boolean clientExist(Long id) {
        return clientRepository.existsById(id);
    }


}
