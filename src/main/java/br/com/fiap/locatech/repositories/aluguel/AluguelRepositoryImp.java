package br.com.fiap.locatech.repositories.aluguel;

import br.com.fiap.locatech.entities.Aluguel;
import br.com.fiap.locatech.entities.Aluguel;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AluguelRepositoryImp implements AluguelRepository {
    private final JdbcClient jdbcClient;

    public AluguelRepositoryImp(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<Aluguel> buscarPorId(Long aluguelId) {
        return this.jdbcClient
                .sql(
                    "SELECT a.aluguel_id, a.veiculo_id, a.data_inicio, a.data_fim, a.valor_total, " +
                    "p.pessoa_id pessoa_id, p.nome pessoa_nome, p.cpf pessoa_cpf, " +
                    "v.modelo veiculo_modelo, v.veiculo_id veiculo_id " +
                    "FROM alugueis a " +
                    "INNER JOIN pessoas p ON a.pessoa_id = p.pessoa_id " +
                    "INNER JOIN veiculos v ON a.veiculo_id = v.veiculo_id " +
                    "WHERE a.aluguel_id = :aluguelId"
                )
                .param("aluguelId", aluguelId)
                .query(Aluguel.class)
                .optional();
    }

    @Override
    public List<Aluguel> buscarTodos(int size, int offset) {
        return this.jdbcClient
                .sql(
                    "SELECT a.aluguel_id, a.veiculo_id, a.data_inicio, a.data_fim, a.valor_total, " +
                    "p.pessoa_id pessoa_id, p.nome pessoa_nome, p.cpf pessoa_cpf, " +
                    "v.modelo veiculo_modelo, v.veiculo_id veiculo_id " +
                    "FROM alugueis a " +
                    "INNER JOIN pessoas p ON a.pessoa_id = p.pessoa_id " +
                    "INNER JOIN veiculos v ON a.veiculo_id = v.veiculo_id " +
                    "ORDER BY a.aluguel_id DESC LIMIT :size OFFSET :offset"
                )
                .param("size", size)
                .param("offset", offset)
                .query(Aluguel.class)
                .list();
    }

    @Override
    public Integer salvar(Aluguel aluguel) {
        return this.jdbcClient
                .sql(
                    "INSERT INTO alugueis (pessoa_id, veiculo_id, data_inicio, data_fim, valor_total) " +
                    "VALUES (:pessoaId, :veiculoId, :dataInicio, :dataFim, :valorTotal)"
                )
                .param("pessoaId", aluguel.getPessoaId())
                .param("veiculoId", aluguel.getVeiculoId())
                .param("dataInicio", aluguel.getDataInicio())
                .param("dataFim", aluguel.getDataFim())
                .param("valorTotal", aluguel.getValorTotal())
                .update();
    }

    @Override
    public Integer atualizar(Aluguel aluguel, Long aluguelId) {
        return this.jdbcClient
                .sql(
                    "UPDATE alugueis SET " +
                    "pessoa_id = :pessoaId, " +
                    "veiculo_id = :veiculoId, " +
                    "data_inicio = :dataInicio, " +
                    "data_fim = :dataFim, " +
                    "valor_total = :valorTotal, " +
                    "WHERE aluguel_id = :aluguelId"
                )
                .param("pessoaId", aluguel.getPessoaId())
                .param("veiculoId", aluguel.getVeiculoId())
                .param("dataInicio", aluguel.getDataInicio())
                .param("dataFim", aluguel.getDataFim())
                .param("valorTotal", aluguel.getValorTotal())
                .update();
    }

    @Override
    public Integer deletar(Long aluguelId) {
        return this.jdbcClient
                .sql("DELETE FROM alugueis WHERE aluguel_id = :aluguelId")
                .param("aluguelId", aluguelId)
                .update();
    }
}
