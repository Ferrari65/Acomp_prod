package canaPrev.controller;

import canaPrev.dto.TalhaoRequest;
import canaPrev.entity.Talhao;
import canaPrev.service.TalhaoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/talhoes")
@Tag(name = "Talhões")
public class TalhaoController {

    private final TalhaoService service;

    public TalhaoController(TalhaoService service) {
        this.service = service;
    }

    @PostMapping
    public Talhao salvar(@RequestBody TalhaoRequest request){

        return service.salvar(
                request.getSetorId(),
                request.getCodigo()
        );

    }

    @GetMapping
    public List<Talhao> listar(){
        return service.listar();
    }

    @GetMapping("/setor/{setorId}")
    public List<Talhao> listarPorSetor(@PathVariable Long setorId){
        return service.listarPorSetor(setorId);
    }

}