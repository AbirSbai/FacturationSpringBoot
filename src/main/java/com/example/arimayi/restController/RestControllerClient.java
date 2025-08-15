package com.example.arimayi.restController;

import com.example.arimayi.entities.Client;
import com.example.arimayi.exception.ClientNotFoundException;
import com.example.arimayi.service.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/client")

public class RestControllerClient {
    private ClientService clientService;
    @PostMapping("/add")
    public Client ajoutClient(@RequestBody Client client){
        return clientService.creerClient(client) ;
    }
    @GetMapping("/all")
    public List<Client> clients(){
        return clientService.listeClients();
    }

    @GetMapping("/{id}")
    public Client afficheClient( @PathVariable  long id){
        if(!clientService.clientExist(id) )throw new ClientNotFoundException() ;
        return clientService.detailClient(id);
    }








}
