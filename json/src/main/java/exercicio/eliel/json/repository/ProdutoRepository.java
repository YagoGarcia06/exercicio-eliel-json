
package exercicio.eliel.json.repository;

import exercicio.eliel.json.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
