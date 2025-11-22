package thiagosbarros.micro.pedidos.publisher.dto.publisher;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import thiagosbarros.micro.pedidos.model.Pedido;
import thiagosbarros.micro.pedidos.publisher.dto.DetalhePedidoDTO;

@Mapper(componentModel = "spring")
public interface DetalhePedidoMapper {

    @Mapping(target = "idPedido", source = "id")
    @Mapping(target = "idCliente", source = "idCliente")
    @Mapping(target = "nome", source = "dadosCliente.nome")
    @Mapping(target = "cpf", source = "dadosCliente.cpf")
    @Mapping(target = "logradouro", source = "dadosCliente.logradouro")
    @Mapping(target = "numero", source = "dadosCliente.numero")
    @Mapping(target = "bairro", source = "dadosCliente.bairro")
    @Mapping(target = "email", source = "dadosCliente.email")
    @Mapping(target = "telefone", source = "dadosCliente.telefone")
    @Mapping(target = "dataPedido", source = "dataPedido",dateFormat = "yyyy-MM-dd")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "total", source = "total")
    @Mapping(target = "itens", source = "itens")
    DetalhePedidoDTO toDetalhePedidoDTO(Pedido pedido);
}
