package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.ClientDto;
import tn.esprit.autoloc.Entities.Client;

import java.util.List;

public interface IClient {
    Client addClient(Client client);
    Client updateClient(Client client);
    void deleteClient(Long id);
    List<Client> retrieveClients();
    Client retrieveById(Long id);
    ClientDto retrieveClientDtoById(Long id);
    ClientDto addClientDto(ClientDto clientDto);


}
