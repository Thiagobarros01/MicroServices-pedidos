package thiagosbarros.micro.produtos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import thiagosbarros.micro.produtos.exception.NotFoundException;
import thiagosbarros.micro.produtos.model.Produto;
import thiagosbarros.micro.produtos.repository.ProdutoRepository;
@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    @Transactional
    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    @Transactional(readOnly = true)
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Produto não encontrado!"));
    }



}
