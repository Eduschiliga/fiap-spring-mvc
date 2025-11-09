package br.com.fiap.locatech.services.veiculo;

import br.com.fiap.locatech.entities.Veiculo;
import br.com.fiap.locatech.services.exceptions.ResourceNotFoundException;
import br.com.fiap.locatech.repositories.veiculo.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class VeiculoService {
    private final VeiculoRepository veiculoRepository;

    public List<Veiculo> buscarTodos(int page, int size) {
        int offset = calcularOffset(page, size);
        return veiculoRepository.buscarTodos(size, offset);
    }

    private int calcularOffset(int page, int size) {
        return (page - 1) * size;
    }

    public Veiculo buscarPorId(Long veiculoId) {
        return veiculoRepository.buscarPorId(veiculoId)
                .orElseThrow(() -> new ResourceNotFoundException("Veículo #" + veiculoId + " não encontrado"));
    }

    public void salvar(Veiculo veiculo) {
        Integer resultado = veiculoRepository.salvar(veiculo);
        Assert.state(resultado == 1, "Erro ao salvar veículo");
    }

    public void atualizar(Veiculo veiculo, Long veiculoId) {
        Integer resultado = veiculoRepository.atualizar(veiculo, veiculoId);
        validarResultado(veiculoId, resultado);
    }


    public void excluir(Long veiculoId) {
        Integer resultado = veiculoRepository.deletar(veiculoId);
        validarResultado(veiculoId, resultado);
    }

    private void validarResultado(Long veiculoId, Integer resultado) {
        if (resultado == 0) {
            throw new ResourceNotFoundException("Veículo não encontrado #" + veiculoId);
        }
    }
}
