package br.com.fiap.locatech.repositories.aluguel;

import br.com.fiap.locatech.entities.Aluguel;

import java.util.List;
import java.util.Optional;

public interface AluguelRepository {
    Optional<Aluguel> buscarPorId(Long aluguelId);

    List<Aluguel> buscarTodos(int size, int offset);

    Integer salvar(Aluguel aluguel);

    Integer atualizar(Aluguel aluguel, Long aluguelId);

    Integer deletar(Long aluguelId);

}
