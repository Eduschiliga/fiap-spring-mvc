package br.com.fiap.locatech.entities;


import lombok.*;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class Pessoa {
    private Long pessoaId;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
}