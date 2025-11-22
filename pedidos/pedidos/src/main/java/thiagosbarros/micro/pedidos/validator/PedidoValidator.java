package thiagosbarros.micro.pedidos.validator;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import thiagosbarros.micro.pedidos.client.ClienteClient;
import thiagosbarros.micro.pedidos.client.ProdutoClient;
import thiagosbarros.micro.pedidos.client.representation.ClienteRepresentation;
import thiagosbarros.micro.pedidos.client.representation.ProdutoRepresentation;
import thiagosbarros.micro.pedidos.exception.ValidatorException;
import thiagosbarros.micro.pedidos.model.ItemPedido;
import thiagosbarros.micro.pedidos.model.Pedido;

@Component
@RequiredArgsConstructor
@Slf4j
public class PedidoValidator {

    private final ProdutoClient produtoClient;
    private final ClienteClient clienteClient;

    public void validar(Pedido pedido) {
        Long idCliente = pedido.getIdCliente();
        validarCliente(idCliente);
        pedido.getItens().forEach(this::validarItem);
    }

    private void validarCliente(Long idCliente) {
        try{
           var resposta = clienteClient.obterClientePorId(idCliente);
           ClienteRepresentation cliente = resposta.getBody();
           log.info("cliente de codigo {} encontrado {}", cliente.idCliente(), cliente.nome());
        }
        catch(FeignException.NotFound e ){
            var message = String.format("Cliente de código %d não encontrado", idCliente);
            throw new ValidatorException("CodigoCliente", message );
        }
    }

    private void validarItem(ItemPedido itemPedido) {
        try{
            var response = produtoClient.buscarProdutoPorId(itemPedido.getCodigoProduto());
            ProdutoRepresentation produto = response.getBody();
            log.info("Produto de codigo {} encontrado {}", produto.id(), produto.nome());

        }catch (FeignException.NotFound e){
            var message = String.format("Produto de código %d não encontrado", itemPedido.getCodigoProduto());
            throw new ValidatorException("CodigoCliente", message );
        }
    }

}
