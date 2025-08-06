package br.ufpb.dcx.dsc.figurinhas.controller;

import br.ufpb.dcx.dsc.figurinhas.dto.FigurinhaDTO;
import br.ufpb.dcx.dsc.figurinhas.models.Figurinha;
import br.ufpb.dcx.dsc.figurinhas.services.FigurinhaService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path="/api")
public class FigurinhaController {
    private final ModelMapper modelMapper;
    private final FigurinhaService todoService;

    public FigurinhaController(FigurinhaService todoService, ModelMapper modelMapper) {
        this.todoService = todoService;
        this.modelMapper = modelMapper;
    }

    @GetMapping(path = "/figurinhas/{figurinhaId}")
    public FigurinhaDTO getFigurinha(@PathVariable Long figurinhaId){
        Figurinha f =  todoService.getFigurinha(figurinhaId);
        return convertToDTO(f);
    }

    @GetMapping("/figurinhas")
    public List<FigurinhaDTO> getFilteredFigurinhas(@RequestParam(name="country", required = false) Long countryId){
        List<Figurinha> figurinhas = todoService.listFigurinhas(countryId);
        return figurinhas.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @PostMapping("/figurinhas")
    public FigurinhaDTO createFigurinha(@RequestBody FigurinhaDTO figurinhaDTO){
        Figurinha f = convertToEntity(figurinhaDTO);
        Figurinha figurinhaCreated = todoService.saveFigurinha(f);
        return convertToDTO(figurinhaCreated);
    }

    @PutMapping("/figurinhas/{figurinhaId}")
    public FigurinhaDTO updateFigurinha(@PathVariable Long figurinhaId, @RequestBody FigurinhaDTO figurinhaDTO){
        Figurinha f = convertToEntity(figurinhaDTO);
        Figurinha figurinhaCreated = todoService.updateFigurinha(figurinhaId, f);
        return convertToDTO(figurinhaCreated);
    }

    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/figurinhas/{figurinhaId}")
    public void deleteFigurinha(@PathVariable Long figurinhaId){
        todoService.deleteFigurinha(figurinhaId);
    }

    private FigurinhaDTO convertToDTO(Figurinha figurinha) {
        return modelMapper.map(figurinha, FigurinhaDTO.class);
    }

    private Figurinha convertToEntity(FigurinhaDTO figurinhaDTO) {
        return modelMapper.map(figurinhaDTO, Figurinha.class);
    }
}
