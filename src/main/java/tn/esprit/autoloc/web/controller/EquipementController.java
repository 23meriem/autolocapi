package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.EquipementRequestDTO;
import tn.esprit.autoloc.dto.EquipementResponseDTO;
import tn.esprit.autoloc.service.IEquipementService;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
public class EquipementController {

    private final IEquipementService equipementService;

    public EquipementController(IEquipementService equipementService) {
        this.equipementService = equipementService;
    }

    @PostMapping("/post")
    public EquipementResponseDTO addEquipement(@Valid @RequestBody EquipementRequestDTO dto) {
        return equipementService.addEquipement(dto);
    }

    @GetMapping("/getall")
    public List<EquipementResponseDTO> getAllEquipements() {
        return equipementService.getAllEquipements();
    }

    @GetMapping("/getbyid/{id}")
    public EquipementResponseDTO getEquipementById(@PathVariable("id") Long id) {
        return equipementService.getEquipementById(id);
    }

    @PutMapping("/modify/{id}")
    public EquipementResponseDTO updateEquipement(@PathVariable("id") Long id,
                                                  @Valid @RequestBody EquipementRequestDTO dto) {
        return equipementService.updateEquipement(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteEquipement(@PathVariable("id") Long id) {
        equipementService.deleteEquipement(id);
    }
}
