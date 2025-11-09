package br.com.fiap.locatech.model.dto.aluguel;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AluguelRequestDTO(
        @Schema(description = "Identificador da pessoa que está alugando o veículo")
        @NotNull(message = "O Identificador da Pessoa não pode ser nulo")
        Long pessoaId,

        @Schema(description = "Identificador do carro que está sendo alugado")
        @NotNull(message = "O Identificador da Pessoa não pode ser nulo")
        Long veiculoId,

        @Schema(description = "Data de início do aluguel")
        LocalDate dataInicio,

        @Schema(description = "Data de fim do aluguel")
        LocalDate dataFim) {
}
