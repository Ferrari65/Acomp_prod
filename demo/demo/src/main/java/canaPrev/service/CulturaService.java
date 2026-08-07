package canaPrev.service;

import canaPrev.entity.Cultura;
import canaPrev.repository.CulturaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CulturaService {

    private final CulturaRepository repository;

    public CulturaService(CulturaRepository repository) {
        this.repository = repository;
    }

    public Cultura salvar(Cultura cultura){

        if(repository.existsByNome(cultura.getNome())){
            throw new RuntimeException("Já existe uma cultura com esse nome.");
        }

        return repository.save(cultura);
    }

    public List<Cultura> listar(){
        return repository.findAll();
    }

    public List<Cultura> listarAtivas(){
        return repository.findByAtivoTrue();
    }

}