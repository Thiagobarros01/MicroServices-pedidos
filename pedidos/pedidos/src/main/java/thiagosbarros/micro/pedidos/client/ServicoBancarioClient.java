package thiagosbarros.micro.pedidos.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import thiagosbarros.micro.pedidos.model.Pedido;

import java.util.UUID;

@Component
@Slf4j
public class ServicoBancarioClient {

    public String solicitarPagamento(Pedido pedido) {
        log.info("Solicitando pagamento para o pedido de codigo: {}", pedido.getId());
        return UUID.randomUUID().toString();
    }
}
