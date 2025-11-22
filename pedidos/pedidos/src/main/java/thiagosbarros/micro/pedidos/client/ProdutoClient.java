package thiagosbarros.micro.pedidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import thiagosbarros.micro.pedidos.client.representation.ProdutoRepresentation;

@FeignClient(name = "produtos", url = "${icompras.pedidos.clientes.produtos.url}")
public interface ProdutoClient {

   @GetMapping("{id}")
   ResponseEntity<ProdutoRepresentation> buscarProdutoPorId(@PathVariable Long id);

}
