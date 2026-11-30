package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.AgenceRequestDTO;
import tn.esprit.autoloc.dto.AgenceResponseDTO;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.List;

@Service
public class AgenceService implements IAgenceService {

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;
    private final AgenceMapper agenceMapper;

    public AgenceService(AgenceRepository agenceRepository,
                         VehiculeRepository vehiculeRepository,
                         AgenceMapper agenceMapper) {
        this.agenceRepository = agenceRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.agenceMapper = agenceMapper;
    }

    @Override
    @Transactional
    public AgenceResponseDTO addAgence(AgenceRequestDTO dto) {
        Agence agence = agenceMapper.toEntity(dto);
        return agenceMapper.toDto(agenceRepository.save(agence));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenceResponseDTO> getAllAgences() {
        return agenceRepository.findAll().stream()
                .map(agenceMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AgenceResponseDTO getAgenceById(Long id) {
        return agenceMapper.toDto(findAgenceOrThrow(id));
    }

    @Override
    @Transactional
    public AgenceResponseDTO updateAgence(Long id, AgenceRequestDTO dto) {
        Agence agence = findAgenceOrThrow(id);
        agenceMapper.updateEntity(agence, dto);
        return agenceMapper.toDto(agenceRepository.save(agence));
    }

    @Override
    @Transactional
    public void deleteAgence(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new EntityNotFoundException("Agence introuvable : " + id);
        }
        agenceRepository.deleteById(id);
    }

    @Override
    @Transactional
    public AgenceResponseDTO affecterVehiculeAAgence(Long idAgence, Long idVehicule) {
        Agence agence = findAgenceOrThrow(idAgence);
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable : " + idVehicule));
        vehicule.setAgence(agence);
        vehiculeRepository.save(vehicule);
        return agenceMapper.toDto(agence);
    }

    private Agence findAgenceOrThrow(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + id));
    }
}