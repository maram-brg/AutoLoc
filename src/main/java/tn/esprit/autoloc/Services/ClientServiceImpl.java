package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.ClientDto;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.Repositories.IClientRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClient {

    private final IClientRepo clientRepo;
    private final IClientMapper clientMapper;

    @Override
    public Client addClient(Client client) {
        if (client.getIdClient() != null) {
            throw new IllegalArgumentException("L'identifiant doit être absent à la création");
        }
        validate(client);
        return clientRepo.save(client);
    }

    @Override
    public Client updateClient(Client client) {
        Client existing = retrieveById(client.getIdClient());
        existing.setNom(client.getNom());
        existing.setPrenom(client.getPrenom());
        existing.setEmail(client.getEmail());
        existing.setTelephone(client.getTelephone());
        existing.setNumPermis(client.getNumPermis());
        existing.setDateInscription(client.getDateInscription());
        validate(existing);
        return clientRepo.save(existing);
    }

    private void validate(Client client) {
        if (isBlank(client.getEmail()) || isBlank(client.getNumPermis())) {
            throw new IllegalArgumentException("L'email et le numéro de permis sont obligatoires");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    @Override
    public void deleteClient(Long id) {
        if (!clientRepo.existsById(id)) {
            throw new ResourceNotFoundException("Client introuvable : " + id);
        }
        clientRepo.deleteById(id);
    }

    @Override
    public List<Client> retrieveClients() {
        return clientRepo.findAll();
    }

    @Override
    public Client retrieveById(Long id) {
        return clientRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + id));
    }

    @Override
    public ClientDto retrieveClientDtoById(Long id) {
        Client client =clientRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + id));
        return clientMapper.convertToDto(client);
    }

    @Override
    public ClientDto addClientDto(ClientDto clientDto) {
        Client client = clientMapper.convertToEntity(clientDto);
        Client saved = clientRepo.save(client);
        return clientMapper.convertToDto(saved);
    }
}
