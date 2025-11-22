package thiagosbarros.micro.pedidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import thiagosbarros.micro.pedidos.client.representation.ClienteRepresentation;

@FeignClient(name = "clientes", url = "${icompras.pedidos.clientes.clientes.url}")
public interface ClienteClient {

    @GetMapping("{id}")
    ResponseEntity<ClienteRepresentation> obterClientePorId(@PathVariable("id") Long id);

}
