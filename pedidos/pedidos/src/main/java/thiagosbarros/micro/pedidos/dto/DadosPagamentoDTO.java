package thiagosbarros.micro.pedidos.dto;

import thiagosbarros.micro.pedidos.enums.TipoPagamento;

public record DadosPagamentoDTO(String dados,
                                TipoPagamento tipoPagamento) {
}
