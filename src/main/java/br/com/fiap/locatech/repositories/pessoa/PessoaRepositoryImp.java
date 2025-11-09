package br.com.fiap.locatech.repositories.pessoa;

import br.com.fiap.locatech.entities.Pessoa;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PessoaRepositoryImp implements PessoaRepository {

    private final JdbcClient jdbcClient;

    public PessoaRepositoryImp(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<Pessoa> buscarPorId(Long pessoaId) {
        return this.jdbcClient
                .sql("SELECT * FROM pessoas WHERE pessoa_id = :pessoaId")
                .param("pessoaId", pessoaId)
                .query(Pessoa.class)
                .optional();
    }

    @Override
    public List<Pessoa> buscarTodos(int size, int offset) {
        return this.jdbcClient
                .sql("SELECT * FROM pessoas ORDER BY nome ASC LIMIT :size OFFSET :offset ")
                .param("size", size)
                .param("offset", offset)
                .query(Pessoa.class)
                .list();
    }

    @Override
    public Integer salvar(Pessoa pessoa) {
        return this.jdbcClient
                .sql(
                        "INSERT INTO pessoas (nome, cpf, telefone, email) " +
                                "VALUES (:nome, :cpf, :telefone, :email)"
                )
                .param("nome", pessoa.getNome())
                .param("cpf", pessoa.getCpf())
                .param("telefone", pessoa.getTelefone())
                .param("email", pessoa.getEmail())
                .update();
    }

    @Override
    public Integer atualizar(Pessoa pessoa, Long pessoaId) {
        return this.jdbcClient
                .sql("UPDATE pessoas SET " +
                        "nome = :nome, " +
                        "cpf = :cpf, " +
                        "telefone = :telefone, " +
                        "email = :email, " +
                        "WHERE pessoa_id = :pessoaId"
                )
                .param("pessoaId", pessoaId)
                .param("nome", pessoa.getNome())
                .param("cpf", pessoa.getCpf())
                .param("telefone", pessoa.getTelefone())
                .param("email", pessoa.getEmail())
                .update();
    }

    @Override
    public Integer deletar(Long pessoaId) {
        return this.jdbcClient
                .sql("DELETE FROM pessoas WHERE pessoa_id = :pessoaId")
                .param("pessoaId", pessoaId)
                .update();
    }
}
