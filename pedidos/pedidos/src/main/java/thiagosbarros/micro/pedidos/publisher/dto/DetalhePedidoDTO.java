package thiagosbarros.micro.pedidos.publisher.dto;

import thiagosbarros.micro.pedidos.enums.StatusPedido;

import java.math.BigDecimal;
import java.util.List;

public record DetalhePedidoDTO(
        Long idPedido,
        Long idCliente,
        String nome,
        String cpf,
        String logradouro,
        String numero,
        String bairro,
        String email,
        String telefone,
        String dataPedido,
        BigDecimal total,
        StatusPedido status,
        List<DetalheItemPedidoDTO> itens
) {
}
