package canaPrev.service;

import canaPrev.entity.Setor;
import canaPrev.entity.Talhao;
import canaPrev.repository.SetorRepository;
import canaPrev.repository.TalhaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TalhaoService {

    private final TalhaoRepository repository;
    private final SetorRepository setorRepository;

    public TalhaoService(TalhaoRepository repository,
                         SetorRepository setorRepository) {
        this.repository = repository;
        this.setorRepository = setorRepository;
    }

    public Talhao salvar(Long setorId, Integer codigo){

        Setor setor = setorRepository.findById(setorId)
                .orElseThrow(() -> new RuntimeException("Setor não encontrado"));

        if(repository.existsByCodigoAndSetorId(codigo, setorId)){
            throw new RuntimeException("Talhão já cadastrado neste setor.");
        }

        Talhao talhao = new Talhao();
        talhao.setCodigo(codigo);
        talhao.setSetor(setor);

        return repository.save(talhao);
    }

    public List<Talhao> listar(){
        return repository.findAll();
    }

    public List<Talhao> listarPorSetor(Long setorId){
        return repository.findBySetorId(setorId);
    }

}