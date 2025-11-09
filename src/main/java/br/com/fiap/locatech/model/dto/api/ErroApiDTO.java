package br.com.fiap.locatech.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErroApiDTO {
    private String mensagem;
    private Integer status;
}
