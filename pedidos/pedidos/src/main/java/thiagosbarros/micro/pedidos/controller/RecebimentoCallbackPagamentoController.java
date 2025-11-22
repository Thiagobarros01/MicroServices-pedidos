package thiagosbarros.micro.pedidos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import thiagosbarros.micro.pedidos.dto.RecebimentoCallbackDTO;
import thiagosbarros.micro.pedidos.service.PedidoService;

@RestController
@RequestMapping("/pedidos/callback-pagamentos")
@RequiredArgsConstructor
public class RecebimentoCallbackPagamentoController {

    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<Object> atualizarStatusPagamento(@RequestBody RecebimentoCallbackDTO body,
                                                           @RequestHeader(required = true, name = "apiKey") String apiKey
    ){

        pedidoService.atualizarStatusPagamento(body);
        return ResponseEntity.ok().build();
    }

}
