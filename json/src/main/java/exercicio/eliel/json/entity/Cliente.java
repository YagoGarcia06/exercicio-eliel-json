package exercicio.eliel.json.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "products")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cliente;

    @OneToMany(mappedBy = "clienteRef", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Produto> products;
}