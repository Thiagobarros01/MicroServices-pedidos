package thiagosbarros.micro.pedidos.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import thiagosbarros.micro.pedidos.client.ClienteClient;
import thiagosbarros.micro.pedidos.client.ProdutoClient;
import thiagosbarros.micro.pedidos.client.ServicoBancarioClient;
import thiagosbarros.micro.pedidos.dto.NovoPedidoDto;
import thiagosbarros.micro.pedidos.dto.RecebimentoCallbackDTO;
import thiagosbarros.micro.pedidos.enums.StatusPedido;
import thiagosbarros.micro.pedidos.enums.TipoPagamento;
import thiagosbarros.micro.pedidos.mapper.PedidoMapper;
import thiagosbarros.micro.pedidos.model.DadosPagamento;
import thiagosbarros.micro.pedidos.model.ItemPedido;
import thiagosbarros.micro.pedidos.model.Pedido;
import thiagosbarros.micro.pedidos.publisher.dto.DetalhePedidoDTO;
import thiagosbarros.micro.pedidos.publisher.dto.PagamentoPublisher;
import thiagosbarros.micro.pedidos.publisher.dto.publisher.DetalhePedidoMapper;
import thiagosbarros.micro.pedidos.repository.ItemPedidoRepository;
import thiagosbarros.micro.pedidos.repository.PedidoRepository;
import thiagosbarros.micro.pedidos.validator.PedidoValidator;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ItemPedidoRepository itemPedidoRepository;
    private final PedidoValidator validator;
    private final PedidoMapper pedidoMapper;
    private final ServicoBancarioClient servicoBancarioClient;
    private final ClienteClient clienteClient;
    private final ProdutoClient produtoClient;
    private final DetalhePedidoMapper detalhePedidoMapper;

    private final PagamentoPublisher pagamentoPublisher;

    @Transactional
    public Pedido criarPedido(NovoPedidoDto pedidoDto) {
        Pedido pedido = pedidoMapper.toEntity(pedidoDto);
        validator.validar(pedido);
        pedidoRepository.save(pedido);

        var chavePagamento = servicoBancarioClient.solicitarPagamento(pedido);
        pedido.setChavePagamento(chavePagamento);

        return pedido;

    }

    @Transactional
    public void atualizarStatusPagamento(RecebimentoCallbackDTO body) {

        Optional<Pedido> pedidoEncontrado = pedidoRepository
                .findByIdAndChavePagamento(body.id(), body.chavePagamento());

        if(pedidoEncontrado.isEmpty()){
            var msg = String.format("Pedido de código %d e chave de pagamento %s não encontrado", body.id(), body.chavePagamento());
            log.error(msg);
            return;
        }
        Pedido pedido = pedidoEncontrado.get();
        if(body.status()){
            prepararEPublicarPedidoPago(body, pedido);
        }else{
            pedido.setStatus(StatusPedido.ERRO_PAGAMENTO);
            pedido.setObservacoes(body.observacoes());
        }
    }

    private void prepararEPublicarPedidoPago(RecebimentoCallbackDTO body, Pedido pedido) {
        pedido.setStatus(StatusPedido.PAGO);
        pedido.setChavePagamento(body.chavePagamento());
        carregarDadosCliente(pedido);
        carregarItensPedido(pedido);
        pagamentoPublisher.publish(pedido);
    }

    @Transactional
    public void adicionarNovoPagamento(Long idPedido, String dados, TipoPagamento tipoPagamento){

        var pedidoEncontrado = pedidoRepository.findById(idPedido);
        if(pedidoEncontrado.isEmpty()){
            return;
        }
        Pedido pedido = pedidoEncontrado.get();
        DadosPagamento dadosPagamento = new DadosPagamento();
        dadosPagamento.setTipoPagamento(tipoPagamento);
        dadosPagamento.setDados(dados);

        pedido.setDadosPagamento(dadosPagamento);
        pedido.setStatus(StatusPedido.REALIZADO);
        pedido.setObservacoes("Novo pagamento realizado, aguardando o processamento.");

        String novaChavePagamento = servicoBancarioClient.solicitarPagamento(pedido);
        pedido.setChavePagamento(novaChavePagamento);

        pedidoRepository.save(pedido);
    }

    public DetalhePedidoDTO carregarDadosCompletoPedido(Long idPedido){
        Optional<Pedido> pedido = pedidoRepository.findById(idPedido);
        pedido.ifPresent(this::carregarDadosCliente);
        pedido.ifPresent(this::carregarItensPedido);

        return detalhePedidoMapper.toDetalhePedidoDTO(pedido.get());
    }
    private void carregarDadosCliente(Pedido pedido){
        Long idCliente = pedido.getIdCliente();
        var response = clienteClient.obterClientePorId(idCliente);
        pedido.setDadosCliente(response.getBody());
    }

    private void carregarItensPedido(Pedido pedido){
        List<ItemPedido> itens = itemPedidoRepository.findByPedido(pedido);
        pedido.setItens(itens);
        pedido.getItens().forEach(this::carregarDadosProduto);
    }

    private void carregarDadosProduto(ItemPedido itemPedido){
        Long idProduto = itemPedido.getCodigoProduto();
        var response = produtoClient.buscarProdutoPorId(idProduto);
        itemPedido.setNome(response.getBody().nome());
    }


}
