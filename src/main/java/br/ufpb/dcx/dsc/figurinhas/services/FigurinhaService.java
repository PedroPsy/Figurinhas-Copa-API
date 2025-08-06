package br.ufpb.dcx.dsc.figurinhas.services;

import br.ufpb.dcx.dsc.figurinhas.exception.FigurinhaNotFoundException;
import br.ufpb.dcx.dsc.figurinhas.models.Figurinha;
import br.ufpb.dcx.dsc.figurinhas.repository.FigurinhaRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class FigurinhaService {
    
    private final FigurinhaRepository figurinhaRepository;

    FigurinhaService(FigurinhaRepository figurinhaRepository) {
       this.figurinhaRepository = figurinhaRepository;
    }
    public Figurinha getFigurinha(Long figurinhaId){
        return figurinhaRepository.findByPessoaId(figurinhaId);
    }

    public List<Figurinha> listFigurinhas(Long countryId) {
        if(countryId == null) throw new IllegalArgumentException("Country Id cannot be null");
        return figurinhaRepository.findALlByCountryId();
    }

    public List<Figurinha> listFigurinhas() {
        return figurinhaRepository.findAll();
    }

    public Figurinha saveFigurinha(Figurinha f) {
        return figurinhaRepository.save(f);
    }

    public void deleteFigurinha(Long figurinhaId) {
        Figurinha deleted = figurinhaRepository.findByPessoaId(figurinhaId);
        if (deleted == null) throw new FigurinhaNotFoundException("Figurinha nao encontrada.");
        figurinhaRepository.deleteById(deleted.getId());
    }

    public Figurinha updateFigurinha(Long id, Figurinha f) {
        Figurinha toUpdate = figurinhaRepository.findByPessoaId(id);
        if (toUpdate == null) throw new FigurinhaNotFoundException("Figurinha nao encontrada.");
        toUpdate.setPlayerName(f.getPlayerName());
        figurinhaRepository.save(toUpdate);
        return toUpdate;
    }
}
