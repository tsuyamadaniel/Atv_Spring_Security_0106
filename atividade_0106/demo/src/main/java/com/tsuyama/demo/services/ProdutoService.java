package com.tsuyama.demo.services;

import com.tsuyama.demo.models.ProdutoModel;
import com.tsuyama.demo.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // serve para passar ao Spring que esta classe cuida das regras de negócio (Lógica do sistema)
public class ProdutoService implements UserDetailsService {

    @Autowired // injeção de dependência, para podermos manipular o banco de dados
    private ProdutoRepository produtoRepository;

    public List<ProdutoModel> buscarTodosProdutos(){
        return  produtoRepository.findAll();
    }

    public ProdutoModel criarProduto(ProdutoModel produtoModel){
        return  produtoRepository.save(produtoModel);
    }

    public Optional<ProdutoModel> buscarProdutoId(Long id){
        return  produtoRepository.findById(id);
    }

    public ProdutoModel atualizarProduto(Long id, ProdutoModel produtoModel){
        ProdutoModel model = produtoRepository.findById(id).get();
        model.setPreco(produtoModel.getPreco());
        model.setEstoque(produtoModel.getEstoque());
        model.setNome(produtoModel.getNome());
        return produtoRepository.save(model);
    }

    public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
    }

    @Override // serve para passar ao Java que está reecrevendo um metodo que foi criado em uma superclasse
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return produtoRepository.findByLogin(username);
    }
}
