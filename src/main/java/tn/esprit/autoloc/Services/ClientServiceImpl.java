package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.Repositories.IClientRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClient {

    private final IClientRepo clientRepo;

    @Override
    public Client addClient(Client client) {
        if (client.getIdClient() != 0) {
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
    public void deleteClient(long id) {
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
    public Client retrieveById(long id) {
        return clientRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + id));
    }
}
