package thiagosbarros.micro.pedidos.model;

import lombok.Getter;
import lombok.Setter;
import thiagosbarros.micro.pedidos.enums.TipoPagamento;

@Getter
@Setter
public class DadosPagamento {
    private String dados;
    private TipoPagamento tipoPagamento;
}
