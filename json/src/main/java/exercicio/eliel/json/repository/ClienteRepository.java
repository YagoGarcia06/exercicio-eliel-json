package exercicio.eliel.json.repository;

import exercicio.eliel.json.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}