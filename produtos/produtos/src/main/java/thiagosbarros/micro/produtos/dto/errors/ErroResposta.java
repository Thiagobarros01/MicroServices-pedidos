package thiagosbarros.micro.produtos.dto.errors;

import java.util.List;

public record ErroResposta(int status, String mensagem, List<ErroCampo> erros) {
}
