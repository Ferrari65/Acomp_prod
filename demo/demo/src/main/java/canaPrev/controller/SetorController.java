package canaPrev.controller;

import canaPrev.entity.Setor;
import canaPrev.service.SetorService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Setores", description = "Operações relacionadas aos setores")
@RestController
@RequestMapping("/setores")
public class SetorController {

    private final SetorService service;

    public SetorController(SetorService setorService) {
        this.service = setorService;
    }

    @PostMapping
    public Setor save(@RequestBody Setor setor){
        return service.save(setor);
    }
    @GetMapping
    public List<Setor> listar(){
        return service.findAll();
    }
}
