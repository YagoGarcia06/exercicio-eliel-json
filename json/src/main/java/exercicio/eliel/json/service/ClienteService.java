package exercicio.eliel.json.service;

import exercicio.eliel.json.entity.Cliente;
import exercicio.eliel.json.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public List<Cliente> listAll() {
        return clienteRepository.findAll();
    }

    public Cliente getById(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente com id " + id + " não encontrado"));
    }

    public Cliente save(Cliente cliente) {
        if (cliente.getProducts() != null) {
            cliente.getProducts().forEach(produto -> produto.setClienteRef(cliente));
        }
        return clienteRepository.save(cliente);
    }
}
