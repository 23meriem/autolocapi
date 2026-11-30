package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.dto.EquipementRequestDTO;
import tn.esprit.autoloc.dto.EquipementResponseDTO;
import tn.esprit.autoloc.mapper.EquipementMapper;
import tn.esprit.autoloc.repository.EquipementRepository;

import java.util.List;

@Service
public class EquipementService implements IEquipementService {

    private final EquipementRepository equipementRepository;
    private final EquipementMapper equipementMapper;

    public EquipementService(EquipementRepository equipementRepository,
                             EquipementMapper equipementMapper) {
        this.equipementRepository = equipementRepository;
        this.equipementMapper = equipementMapper;
    }

    @Override
    @Transactional
    public EquipementResponseDTO addEquipement(EquipementRequestDTO dto) {
        Equipement equipement = equipementMapper.toEntity(dto);
        return equipementMapper.toDto(equipementRepository.save(equipement));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EquipementResponseDTO> getAllEquipements() {
        return equipementRepository.findAll().stream()
                .map(equipementMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EquipementResponseDTO getEquipementById(Long id) {
        return equipementMapper.toDto(findEquipementOrThrow(id));
    }

    @Override
    @Transactional
    public EquipementResponseDTO updateEquipement(Long id, EquipementRequestDTO dto) {
        Equipement equipement = findEquipementOrThrow(id);
        equipementMapper.updateEntity(equipement, dto);
        return equipementMapper.toDto(equipementRepository.save(equipement));
    }

    @Override
    @Transactional
    public void deleteEquipement(Long id) {
        if (!equipementRepository.existsById(id)) {
            throw new EntityNotFoundException("Equipement introuvable : " + id);
        }
        equipementRepository.deleteById(id);
    }

    private Equipement findEquipementOrThrow(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + id));
    }
}
