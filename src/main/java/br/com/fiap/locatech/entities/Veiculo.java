package br.com.fiap.locatech.entities;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class Veiculo {
    private Long veiculoId;
    private String marca;
    private String modelo;
    private String placa;
    private Integer ano;
    private String cor;
    private BigDecimal valorDiaria;
}