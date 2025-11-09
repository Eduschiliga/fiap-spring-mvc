package br.com.fiap.locatech.controllers.pessoa;

import br.com.fiap.locatech.entities.Pessoa;
import br.com.fiap.locatech.services.pessoa.PessoaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("api/loca-tech/v1/pessoas")
public class PessoaController {
    private final PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }

    @GetMapping
    public ResponseEntity<List<Pessoa>> handleBuscarTodos(
            @RequestParam("page") int page,
            @RequestParam("size") int size
    ) {
        return ResponseEntity.ok().body(pessoaService.buscarTodos(page, size));
    }

    @GetMapping("{pessoaId}")
    public ResponseEntity<Pessoa> handleBuscarPorId(@PathVariable Long pessoaId) {
        return ResponseEntity.ok().body(pessoaService.buscarPorId(pessoaId));
    }

    @PostMapping()
    public ResponseEntity<Void> handleSalvar(@RequestBody Pessoa pessoa) {
        pessoaService.salvar(pessoa);
        return ResponseEntity.ok().build();
    }

    @PutMapping("{pessoaId}")
    public ResponseEntity<Void> handleAtualizar(@RequestBody Pessoa pessoa, @PathVariable Long pessoaId) {
        pessoaService.atualizar(pessoa, pessoaId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{pessoaId}")
    public ResponseEntity<Void> handleDeletar(@PathVariable Long pessoaId) {
        pessoaService.excluir(pessoaId);
        return ResponseEntity.noContent().build();
    }
}
