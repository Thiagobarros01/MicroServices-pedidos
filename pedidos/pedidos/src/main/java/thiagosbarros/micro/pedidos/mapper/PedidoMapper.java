package thiagosbarros.micro.pedidos.mapper;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import thiagosbarros.micro.pedidos.dto.NovoPedidoDto;
import thiagosbarros.micro.pedidos.enums.StatusPedido;
import thiagosbarros.micro.pedidos.model.Pedido;
import thiagosbarros.micro.pedidos.publisher.dto.DetalhePedidoDTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Mapper(componentModel = "spring", uses = ItemPedidoMapper.class)
public interface PedidoMapper {

    @Mapping(target = "dadosPagamento", source = "dadosPagamento")
    Pedido toEntity(NovoPedidoDto dto);


    @AfterMapping
    default void afterMapping(@MappingTarget Pedido pedido) {
        pedido.setStatus(StatusPedido.REALIZADO);
        pedido.setDataPedido(LocalDateTime.now());

        var total = calculaTotal(pedido);

        pedido.setTotal(total);

        pedido.getItens().forEach(item -> item.setCodigoPedido(pedido));
    }

    private static BigDecimal calculaTotal(Pedido pedido){
        return pedido.getItens()
                .stream()
                .map(item ->
                        item.getValorUnitario().multiply(BigDecimal.valueOf(item.getQuantidade()) ))
                .reduce(BigDecimal.ZERO,BigDecimal::add).abs();
    }
}
