package canaPrev.service;

import canaPrev.dto.TalhaoRequest;
import canaPrev.entity.Cultura;
import canaPrev.entity.Setor;
import canaPrev.entity.Talhao;
import canaPrev.repository.CulturaRepository;
import canaPrev.repository.SetorRepository;
import canaPrev.repository.TalhaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TalhaoService {

    private final TalhaoRepository repository;
    private final SetorRepository setorRepository;
    private final CulturaRepository culturaRepository;

    public TalhaoService(TalhaoRepository repository,
                         SetorRepository setorRepository,
                         CulturaRepository culturaRepository) {

        this.repository = repository;
        this.setorRepository = setorRepository;
        this.culturaRepository = culturaRepository;
    }

    public Talhao salvar(TalhaoRequest request) {

        Setor setor = setorRepository.findById(request.getSetorId())
                .orElseThrow(() -> new RuntimeException("Setor não encontrado."));

        Cultura cultura = culturaRepository.findById(request.getCulturaId())
                .orElseThrow(() -> new RuntimeException("Cultura não encontrada."));

        if (repository.existsByCodigoAndSetorId(request.getCodigo(), request.getSetorId())) {
            throw new RuntimeException("Talhão já cadastrado neste setor.");
        }

        Talhao talhao = new Talhao();

        talhao.setCodigo(request.getCodigo());
        talhao.setSetor(setor);
        talhao.setCultura(cultura);
        talhao.setDataPlantio(request.getDataPlantio());

        return repository.save(talhao);
    }

    public List<Talhao> listar(){
        return repository.findAll();
    }

    public List<Talhao> listarPorSetor(Long setorId){
        return repository.findBySetorId(setorId);
    }

}