package thiagosbarros.micro.pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiagosbarros.micro.pedidos.model.Pedido;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {


    Optional<Pedido> findByIdAndChavePagamento(Long id, String chavePagamento);
}
