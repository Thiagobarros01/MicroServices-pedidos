package thiagosbarros.micro.pedidos.dto;

import java.util.List;

public record NovoPedidoDto(
    Long idCliente,
    DadosPagamentoDTO dadosPagamento,
    List<ItemPedidoDto> itens
){};
