package thiagosbarros.micro.pedidos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import thiagosbarros.micro.pedidos.dto.AdicaoNovoPagamentoDTO;
import thiagosbarros.micro.pedidos.dto.NovoPedidoDto;
import thiagosbarros.micro.pedidos.model.Pedido;
import thiagosbarros.micro.pedidos.publisher.dto.DetalhePedidoDTO;
import thiagosbarros.micro.pedidos.service.PedidoService;

@RestController
@RequestMapping("pedidos")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<Object> salvarPedido(@RequestBody NovoPedidoDto dto) {
        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pedidoService.criarPedido(dto));
    }

    @PostMapping("pagamentos")
    public ResponseEntity<Void> adicionarNovoPagamento(AdicaoNovoPagamentoDTO dto){
        pedidoService.adicionarNovoPagamento(dto.idPedido(),dto.dados(),dto.tipoPagamento());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("{idPedido}")
    public ResponseEntity<DetalhePedidoDTO> obterDetalhePedido(
            @PathVariable("idPedido") Long idPedido){
            return ResponseEntity.ok(pedidoService.carregarDadosCompletoPedido(idPedido));

    }


}
