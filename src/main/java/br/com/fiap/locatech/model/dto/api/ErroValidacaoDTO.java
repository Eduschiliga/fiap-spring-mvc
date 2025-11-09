package br.com.fiap.locatech.model.dto.api;

import java.util.List;

public record ErroValidacaoDTO(
        List<String> erroList,
        Integer status
) {
}
