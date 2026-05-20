package unicesumar.clienteprodutos.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import unicesumar.clienteprodutos.models.ClienteModel;
import unicesumar.clienteprodutos.repositories.ClienteRepository;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<ClienteModel> findAll() {
        return clienteRepository.findAll();
    }

    public ClienteModel save(ClienteModel cliente) {
        return clienteRepository.save(cliente);
    }
}
