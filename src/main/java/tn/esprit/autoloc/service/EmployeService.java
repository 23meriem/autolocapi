package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeRequestDTO;
import tn.esprit.autoloc.dto.EmployeResponseDTO;
import tn.esprit.autoloc.mapper.EmployeMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EmployeRepository;

import java.util.List;

@Service
public class EmployeService implements IEmployeService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    public EmployeService(EmployeRepository employeRepository,
                          AgenceRepository agenceRepository,
                          EmployeMapper employeMapper) {
        this.employeRepository = employeRepository;
        this.agenceRepository = agenceRepository;
        this.employeMapper = employeMapper;
    }

    @Override
    @Transactional
    public EmployeResponseDTO addEmploye(EmployeRequestDTO dto) {
        Employe employe = employeMapper.toEntity(dto);
        applyRelations(employe, dto);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeResponseDTO> getAllEmployes() {
        return employeRepository.findAll().stream()
                .map(employeMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeResponseDTO getEmployeById(Long id) {
        return employeMapper.toDto(findEmployeOrThrow(id));
    }

    @Override
    @Transactional
    public EmployeResponseDTO updateEmploye(Long id, EmployeRequestDTO dto) {
        Employe employe = findEmployeOrThrow(id);
        employeMapper.updateEntity(employe, dto);
        applyRelations(employe, dto);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    @Transactional
    public void deleteEmploye(Long id) {
        if (!employeRepository.existsById(id)) {
            throw new EntityNotFoundException("Employe introuvable : " + id);
        }
        employeRepository.deleteById(id);
    }

    private void applyRelations(Employe employe, EmployeRequestDTO dto) {
        if (dto.idAgence() != null) {
            employe.setAgence(agenceRepository.findById(dto.idAgence())
                    .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + dto.idAgence())));
        }
    }

    private Employe findEmployeOrThrow(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employe introuvable : " + id));
    }
}
