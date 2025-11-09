package br.com.fiap.locatech.services.pessoa;

import br.com.fiap.locatech.entities.Pessoa;
import br.com.fiap.locatech.services.exceptions.ResourceNotFoundException;
import br.com.fiap.locatech.repositories.pessoa.PessoaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PessoaService {
    private final PessoaRepository pessoaRepository;

    public List<Pessoa> buscarTodos(int page, int size) {
        int offset = calcularOffset(page, size);
        return pessoaRepository.buscarTodos(size, offset);
    }

    private int calcularOffset(int page, int size) {
        return (page - 1) * size;
    }

    public Pessoa buscarPorId(Long pessoaId) {
        return pessoaRepository.buscarPorId(pessoaId)
                .orElseThrow(() -> new ResourceNotFoundException("Pessoa #" + pessoaId + " não encontrado"));
    }

    public void salvar(Pessoa veiculo) {
        Integer resultado = pessoaRepository.salvar(veiculo);
        Assert.state(resultado == 1, "Erro ao salvar pessoa");
    }

    public void atualizar(Pessoa veiculo, Long pessoaId) {
        Integer resultado = pessoaRepository.atualizar(veiculo, pessoaId);
        validarResultado(pessoaId, resultado);
    }


    public void excluir(Long pessoaId) {
        Integer resultado = pessoaRepository.deletar(pessoaId);
        validarResultado(pessoaId, resultado);
    }

    private void validarResultado(Long pessoaId, Integer resultado) {
        if (resultado == 0) {
            throw new ResourceNotFoundException("Pessoa não encontrada #" + pessoaId);
        }
    }
}
