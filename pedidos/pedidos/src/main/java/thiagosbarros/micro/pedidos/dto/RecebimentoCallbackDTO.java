package thiagosbarros.micro.pedidos.dto;

public record RecebimentoCallbackDTO(Long id,
                                     String chavePagamento,
                                     boolean status,
                                     String observacoes) {
}
