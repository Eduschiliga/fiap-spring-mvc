package br.com.fiap.locatech.services.aluguel;

import br.com.fiap.locatech.entities.Aluguel;
import br.com.fiap.locatech.entities.Veiculo;
import br.com.fiap.locatech.services.exceptions.ResourceNotFoundException;
import br.com.fiap.locatech.model.dto.aluguel.AluguelRequestDTO;
import br.com.fiap.locatech.repositories.aluguel.AluguelRepository;
import br.com.fiap.locatech.services.veiculo.VeiculoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AluguelService {
    private final VeiculoService veiculoService;
    private final AluguelRepository aluguelRepository;

    public List<Aluguel> buscarTodos(int page, int size) {
        int offset = calcularOffset(page, size);
        return aluguelRepository.buscarTodos(size, offset);
    }

    private int calcularOffset(int page, int size) {
        return (page - 1) * size;
    }

    public Aluguel buscarPorId(Long aluguelId) {
        return aluguelRepository.buscarPorId(aluguelId)
                .orElseThrow(() -> new ResourceNotFoundException("Aluguel #" + aluguelId + " não encontrado"));
    }

    public void salvar(AluguelRequestDTO aluguelRequestDTO) {
        Aluguel aluguel = obterAluguelPeloRequest(aluguelRequestDTO);

        Integer resultado = aluguelRepository.salvar(aluguel);

        Assert.state(resultado == 1, "Erro ao salvar pessoa");
    }

    private Aluguel obterAluguelPeloRequest(AluguelRequestDTO aluguelRequestDTO) {
        Aluguel aluguel = new Aluguel();

        aluguel.setPessoaId(aluguelRequestDTO.pessoaId());
        aluguel.setVeiculoId(aluguelRequestDTO.veiculoId());
        aluguel.setDataInicio(aluguelRequestDTO.dataInicio());
        aluguel.setDataFim(aluguelRequestDTO.dataFim());
        aluguel.setValorTotal(calcularAluguel(aluguelRequestDTO));

        return aluguel;
    }

    private BigDecimal calcularAluguel(AluguelRequestDTO aluguelRequestDTO) {
        Veiculo veiculo = veiculoService.buscarPorId(aluguelRequestDTO.veiculoId());

        BigDecimal valorDiaria = veiculo.getValorDiaria();
        int diferencaDias = aluguelRequestDTO.dataFim().getDayOfYear() - aluguelRequestDTO.dataInicio().getDayOfYear();

        return valorDiaria.multiply(BigDecimal.valueOf(diferencaDias));
    }

    public void atualizar(Aluguel aluguel, Long aluguelId) {
        Integer resultado = aluguelRepository.atualizar(aluguel, aluguelId);
        validarResultado(aluguelId, resultado);
    }

    public void excluir(Long aluguelId) {
        Integer resultado = aluguelRepository.deletar(aluguelId);
        validarResultado(aluguelId, resultado);
    }

    private void validarResultado(Long aluguelId, Integer resultado) {
        if (resultado == 0) {
            throw new ResourceNotFoundException("Aluguel não encontrado #" + aluguelId);
        }
    }
}
