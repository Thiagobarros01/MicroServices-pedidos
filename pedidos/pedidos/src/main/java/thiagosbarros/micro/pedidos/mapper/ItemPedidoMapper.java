package thiagosbarros.micro.pedidos.mapper;

import org.mapstruct.Mapper;
import thiagosbarros.micro.pedidos.dto.ItemPedidoDto;
import thiagosbarros.micro.pedidos.model.ItemPedido;
import thiagosbarros.micro.pedidos.publisher.dto.DetalheItemPedidoDTO;

@Mapper(componentModel = "spring")
public interface ItemPedidoMapper {
    ItemPedido toEntity(ItemPedidoDto dto);

    DetalheItemPedidoDTO toDetalheItemPedidoDTO(ItemPedido itemPedido);
}
