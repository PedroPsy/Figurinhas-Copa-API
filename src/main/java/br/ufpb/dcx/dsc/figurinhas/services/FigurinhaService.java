package br.ufpb.dcx.dsc.figurinhas.services;

import br.ufpb.dcx.dsc.figurinhas.models.Figurinha;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class FigurinhaService {
    
    private final ArrayList<Figurinha> figurinhaList= new ArrayList<>();

    FigurinhaService(){
        figurinhaList.add(new Figurinha(1L, "Raphinha", "Brasil"));
        figurinhaList.add(new Figurinha(1L, "Vinicius Junior", "Brasil"));
        figurinhaList.add(new Figurinha(2L, "Mbappé", "França"));
        figurinhaList.add(new Figurinha(2L, "Griezmann", "França"));
    }
    public Figurinha getFigurinha(Long figurinhaId){
        int index = this.getFigurinhaIndexById(figurinhaId);
        if(index == -1)
            throw new NoSuchElementException("Figurinha não encontrada");
        return figurinhaList.get(index);
    }

    public List<Figurinha> listFigurinhas(Long countryId) {
        if(countryId == null)
            return figurinhaList;

        return figurinhaList.stream()
                .filter(task -> Objects.equals(task.getCountryId(), countryId))
                .collect(Collectors.toList());
    }

    public List<Figurinha> listFigurinhas() {
        return figurinhaList;
    }

    public Figurinha saveFigurinha(Figurinha f) {
        Figurinha newF = new Figurinha(f.getCountryId(), f.getPlayerName(), f.getCountryName());
        figurinhaList.add(newF);
        return newF;
    }

    public void deleteFigurinha(Long figurinhaId) {
        int index = this.getFigurinhaIndexById(figurinhaId);
        if(index == -1)
            return;
        figurinhaList.remove(index);
    }

    public Figurinha updateFigurinha(Long id, Figurinha f) {
        int index = this.getFigurinhaIndexById(id);
        if(index == -1)
            throw new NoSuchElementException("Figurinha não encontrada");
        Figurinha toUpdate = figurinhaList.get(index);
        toUpdate.setCountryId(f.getCountryId());
        toUpdate.setCountryName(f.getCountryName());
        toUpdate.setPlayerName(f.getPlayerName());
        return toUpdate;
    }

    private int getFigurinhaIndexById(Long figurinhaId) {
        for( int i = 0; i < figurinhaList.size(); i++){
            Figurinha t = figurinhaList.get(i);
            if(figurinhaList.get(i).getId().equals(figurinhaId))
                return i;
        }
        return -1;
    }
}
