package br.com.fiap.locatech.controllers.veiculo;

import br.com.fiap.locatech.entities.Veiculo;
import br.com.fiap.locatech.services.veiculo.VeiculoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("api/loca-tech/v1/veiculos")
public class VeiculoController {
    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }

    @GetMapping
    public ResponseEntity<List<Veiculo>> handleBuscarTodos(
            @RequestParam("page") int page,
            @RequestParam("size") int size
    ) {
        return ResponseEntity.ok().body(veiculoService.buscarTodos(page, size));
    }

    @GetMapping("{veiculoId}")
    public ResponseEntity<Veiculo> handleBuscarPorId(@PathVariable Long veiculoId) {
        return ResponseEntity.ok().body(veiculoService.buscarPorId(veiculoId));
    }

    @PostMapping()
    public ResponseEntity<Void> handleSalvar(@RequestBody Veiculo veiculo) {
        veiculoService.salvar(veiculo);
        return ResponseEntity.ok().build();
    }

    @PutMapping("{veiculoId}")
    public ResponseEntity<Void> handleAtualizar(@RequestBody Veiculo veiculo, @PathVariable Long veiculoId) {
        veiculoService.atualizar(veiculo, veiculoId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{veiculoId}")
    public ResponseEntity<Void> handleDeletar(@PathVariable Long veiculoId) {
        veiculoService.excluir(veiculoId);
        return ResponseEntity.noContent().build();
    }
}
