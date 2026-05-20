package unicesumar.clienteprodutos.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import unicesumar.clienteprodutos.models.ClienteModel;
import unicesumar.clienteprodutos.services.ClienteService;

import java.util.List;

@RestController
@RequestMapping(path = "/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<ClienteModel> listarClientes() {
        return clienteService.findAll();
    }

    @PostMapping
    public ClienteModel adicionarCliente(@RequestBody ClienteModel cliente) {
        return clienteService.save(cliente);
    }

}
