package thiagosbarros.micro.pedidos.client.representation;

public record ClienteRepresentation(
      Long idCliente,
      String nome,
      String cpf,
      String logradouro,
      String numero,
      String bairro,
      String email,
      String telefone
) {
}
