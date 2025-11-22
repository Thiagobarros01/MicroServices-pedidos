package thiagosbarros.micro.pedidos.dto;

public record FieldError(
    String campo,
    String mensagem
) {
}
