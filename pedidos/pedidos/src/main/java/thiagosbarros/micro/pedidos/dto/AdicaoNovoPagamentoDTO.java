package thiagosbarros.micro.pedidos.dto;

import thiagosbarros.micro.pedidos.enums.TipoPagamento;

public record AdicaoNovoPagamentoDTO(Long idPedido, String dados, TipoPagamento tipoPagamento) {
}
