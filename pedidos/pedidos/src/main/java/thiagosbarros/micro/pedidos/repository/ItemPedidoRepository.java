package thiagosbarros.micro.pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import thiagosbarros.micro.pedidos.model.ItemPedido;
import thiagosbarros.micro.pedidos.model.Pedido;

import java.util.List;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {
    @Query(value = "SELECT p FROM ItemPedido p WHERE p.codigoPedido = :pedido ")
    List<ItemPedido> findByPedido(@Param("pedido") Pedido pedido);
}
