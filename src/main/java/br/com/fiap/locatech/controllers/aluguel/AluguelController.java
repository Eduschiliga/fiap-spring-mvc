package br.com.fiap.locatech.controllers.aluguel;

import br.com.fiap.locatech.entities.Aluguel;
import br.com.fiap.locatech.model.dto.aluguel.AluguelRequestDTO;
import br.com.fiap.locatech.services.aluguel.AluguelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("api/loca-tech/v1/alugueis")
@Tag(name = "Alugueis", description = "Controller para o CRUD de Alugueis")
public class AluguelController {
    private final AluguelService aluguelService;

    public AluguelController(AluguelService aluguelService) {
        this.aluguelService = aluguelService;
    }

    @GetMapping
    @Operation(
            description = "Busca todos os alugueis paginados",
            summary = "Busca de veículos",
            responses = {
                    @ApiResponse(description = "Ok", responseCode = "200")
            }
    )
    public ResponseEntity<List<Aluguel>> handleBuscarTodos(
            @RequestParam("page") int page,
            @RequestParam("size") int size
    ) {
        return ResponseEntity.ok().body(aluguelService.buscarTodos(page, size));
    }

    @GetMapping("{aluguelId}")
    public ResponseEntity<Aluguel> handleBuscarPorId(@PathVariable Long aluguelId) {
        return ResponseEntity.ok().body(aluguelService.buscarPorId(aluguelId));
    }

    @PostMapping()
    public ResponseEntity<Void> handleSalvar(@Valid @RequestBody AluguelRequestDTO aluguelRequestDTO) {
        aluguelService.salvar(aluguelRequestDTO);
        return ResponseEntity.ok().build();
    }

    @PutMapping("{aluguelId}")
    public ResponseEntity<Void> handleAtualizar(@RequestBody Aluguel aluguel, @PathVariable Long aluguelId) {
        aluguelService.atualizar(aluguel, aluguelId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{aluguelId}")
    public ResponseEntity<Void> handleDeletar(@PathVariable Long aluguelId) {
        aluguelService.excluir(aluguelId);
        return ResponseEntity.noContent().build();
    }
}
