package thiagosbarros.micro.pedidos.publisher.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import thiagosbarros.micro.pedidos.model.Pedido;
import thiagosbarros.micro.pedidos.publisher.dto.publisher.DetalhePedidoMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class PagamentoPublisher {

    private final DetalhePedidoMapper detalhePedidoMapper;
    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${icompras.config.kafka.topics.pedidos-pagos}")
    private String topico;

    public void publish(Pedido pedido) {
        log.info("Publishing detalhe pedido");

        try{
            var representation = detalhePedidoMapper.toDetalhePedidoDTO(pedido);
            var json = objectMapper.writeValueAsString(representation);
            kafkaTemplate.send(topico, "key", json);
        } catch (JsonProcessingException e){
            log.error("JsonProcessingException", e);
        } catch (RuntimeException e){
            log.error("RuntimeException", e);
        }

    }
}
