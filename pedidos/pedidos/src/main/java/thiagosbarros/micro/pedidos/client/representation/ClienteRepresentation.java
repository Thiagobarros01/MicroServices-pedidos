package thiagosbarros.micro.pedidos.client.representation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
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
