package br.com.fiap.locatech.repositories.veiculo;


import br.com.fiap.locatech.entities.Veiculo;

import java.util.List;
import java.util.Optional;

public interface VeiculoRepository {
    Optional<Veiculo> buscarPorId(Long veiculoId);

    List<Veiculo> buscarTodos(int size, int offset);

    Integer salvar(Veiculo veiculo);

    Integer atualizar(Veiculo veiculo, Long veiculoId);

    Integer deletar(Long veiculoId);
}
