package canaPrev.controller;

import canaPrev.dto.MedicaoRequest;
import canaPrev.dto.MedicaoResponse;
import canaPrev.service.MedicaoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicoes")
@Tag(name = "Medições", description = "Operações relacionadas às medições de porte")
public class MedicaoController {

    private final MedicaoService service;

    public MedicaoController(MedicaoService service) {
        this.service = service;
    }

    @PostMapping
    public MedicaoResponse salvar(@RequestBody MedicaoRequest request) {
        return service.salvar(request);
    }

    @GetMapping
    public List<MedicaoResponse> listar() {
        return service.listar();
    }

    @GetMapping("/talhao/{talhaoId}")
    public List<MedicaoResponse> listarPorTalhao(@PathVariable Long talhaoId) {
        return service.listarPorTalhao(talhaoId);
    }

    @PutMapping("/{id}")
    public MedicaoResponse atualizar(
            @PathVariable Long id,
            @RequestBody MedicaoRequest request) {

        return service.atualizar(id, request);
    }
}