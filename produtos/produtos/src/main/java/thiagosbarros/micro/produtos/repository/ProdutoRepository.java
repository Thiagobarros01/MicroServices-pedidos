package thiagosbarros.micro.produtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiagosbarros.micro.produtos.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
