package thiagosbarros.micro.clientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiagosbarros.micro.clientes.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
