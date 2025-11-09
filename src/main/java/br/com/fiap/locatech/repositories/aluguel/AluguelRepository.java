package br.com.fiap.locatech.repositories.pessoa;

import br.com.fiap.locatech.entities.Pessoa;

import java.util.List;
import java.util.Optional;

public interface PessoaRepository {
    Optional<Pessoa> buscarPorId(Long pessoaId);

    List<Pessoa> buscarTodos(int size, int offset);

    Integer salvar(Pessoa pessoa);

    Integer atualizar(Pessoa pessoa, Long pessoaId);

    Integer deletar(Long pessoaId);

}
