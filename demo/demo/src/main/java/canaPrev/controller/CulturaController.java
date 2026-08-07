package canaPrev.controller;

import canaPrev.entity.Cultura;
import canaPrev.service.CulturaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/culturas")
@Tag(name = "Culturas")
public class CulturaController {

    private final CulturaService service;

    public CulturaController(CulturaService service) {
        this.service = service;
    }

    @PostMapping
    public Cultura salvar(@RequestBody Cultura cultura){
        return service.salvar(cultura);
    }

    @GetMapping
    public List<Cultura> listar(){
        return service.listar();
    }

    @GetMapping("/ativas")
    public List<Cultura> listarAtivas(){
        return service.listarAtivas();
    }
}