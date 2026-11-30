package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.validator.VehiculeValidator;

import java.util.ArrayList;
import java.util.List;

@Service
public class VehiculeService implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;
    private final VehiculeValidator vehiculeValidator;
    private final JournalisationService journalisationService;

    public VehiculeService(VehiculeRepository vehiculeRepository,
                           EquipementRepository equipementRepository,
                           VehiculeMapper vehiculeMapper,
                           VehiculeValidator vehiculeValidator,
                           JournalisationService journalisationService) {
        this.vehiculeRepository = vehiculeRepository;
        this.equipementRepository = equipementRepository;
        this.vehiculeMapper = vehiculeMapper;
        this.vehiculeValidator = vehiculeValidator;
        this.journalisationService = journalisationService;
    }

    @Override
    @Transactional
    public VehiculeResponseDTO addVehicule(VehiculeRequestDTO dto) {
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        vehiculeValidator.valider(vehicule);                       // validation déléguée
        journalisationService.info("Ajout du véhicule {}", vehicule.getImmatriculation());  // log délégué
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> getAllVehicules() {
        return vehiculeRepository.findAll().stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO getVehiculeById(Long id) {
        return vehiculeMapper.toDto(findVehiculeOrThrow(id));
    }

    @Override
    @Transactional
    public VehiculeResponseDTO updateVehicule(Long id, VehiculeRequestDTO dto) {
        Vehicule vehicule = findVehiculeOrThrow(id);
        vehiculeMapper.updateEntity(vehicule, dto);
        vehiculeValidator.valider(vehicule);
        journalisationService.info("Modification du véhicule {}", id);
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public void deleteVehicule(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new EntityNotFoundException("Vehicule introuvable : " + id);
        }
        journalisationService.info("Suppression du véhicule {}", id);
        vehiculeRepository.deleteById(id);
    }

    @Override
    @Transactional
    public VehiculeResponseDTO affecterEquipementAVehicule(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findVehiculeOrThrow(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + idEquipement));
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new ArrayList<>());
        }
        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public void desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findVehiculeOrThrow(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + idEquipement));
        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().remove(equipement);
        }
        vehiculeRepository.save(vehicule);
    }

    private Vehicule findVehiculeOrThrow(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + id));
    }
}