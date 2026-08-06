package canaPrev.service;

import canaPrev.entity.Setor;
import canaPrev.repository.SetorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SetorService {

    private final SetorRepository repository;

    public SetorService(SetorRepository repository) {
        this.repository = repository;
    }
    public Setor save(Setor setor){
        if(repository.existsByCodigo(setor.getCodigo())){
            throw new RuntimeException("Setor já cadastrado");
        }
        return repository.save(setor);
    }
    public List<Setor> findAll(){
        return repository.findAll();
    }
}
