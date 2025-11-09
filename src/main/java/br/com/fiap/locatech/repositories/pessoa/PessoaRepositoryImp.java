package br.com.fiap.locatech.repositories.veiculo;

import br.com.fiap.locatech.entities.Veiculo;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class VeiculoRepositoryImp implements VeiculoRepository {

    private final JdbcClient jdbcClient;

    public VeiculoRepositoryImp(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<Veiculo> buscarPorId(Long veiculoId) {
        return this.jdbcClient
                .sql("SELECT * FROM veiculos WHERE veiculo_id = :veiculoId")
                .param("veiculoId", veiculoId)
                .query(Veiculo.class)
                .optional();
    }

    @Override
    public List<Veiculo> buscarTodos(int size, int offset) {
        return this.jdbcClient
                .sql("SELECT * FROM veiculos ORDER BY veiculo_id DESC LIMIT :size OFFSET :offset ")
                .param("size", size)
                .param("offset", offset)
                .query(Veiculo.class)
                .list();
    }

    @Override
    public Integer salvar(Veiculo veiculo) {
        return this.jdbcClient
                .sql(
                        "INSERT INTO veiculos (marca, modelo, placa, ano, cor, valor_diaria) " +
                                "VALUES (:marca, :modelo, :placa, :ano, :cor, :valor_diaria)"
                )
                .param("marca", veiculo.getMarca())
                .param("modelo", veiculo.getModelo())
                .param("placa", veiculo.getPlaca())
                .param("ano", veiculo.getAno())
                .param("cor", veiculo.getCor())
                .param("valor_diaria", veiculo.getValorDiaria())
                .update();
    }

    @Override
    public Integer atualizar(Veiculo veiculo, Long veiculoId) {
        return this.jdbcClient
                .sql("UPDATE veiculos SET " +
                        "marca = :marca, " +
                        "modelo = :modelo, " +
                        "placa = :placa, " +
                        "ano = :ano, " +
                        "cor = :cor, " +
                        "valor_diaria = :valor_diaria " +
                        "WHERE veiculo_id = :veiculoId"
                )
                .param("veiculoId", veiculoId)
                .param("marca", veiculo.getMarca())
                .param("modelo", veiculo.getModelo())
                .param("placa", veiculo.getPlaca())
                .param("ano", veiculo.getAno())
                .param("cor", veiculo.getCor())
                .param("valor_diaria", veiculo.getValorDiaria())
                .update();
    }

    @Override
    public Integer deletar(Long veiculoId) {
        return this.jdbcClient
                .sql("DELETE FROM veiculos WHERE veiculo_id = :veiculoId")
                .param("veiculoId", veiculoId)
                .update();
    }
}
