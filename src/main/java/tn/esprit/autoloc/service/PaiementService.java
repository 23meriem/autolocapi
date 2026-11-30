package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.dto.PaiementRequestDTO;
import tn.esprit.autoloc.dto.PaiementResponseDTO;
import tn.esprit.autoloc.mapper.PaiementMapper;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.repository.PaiementRepository;

import java.util.List;

@Service
public class PaiementService implements IPaiementService {

    private final PaiementRepository paiementRepository;
    private final ContratRepository contratRepository;
    private final PaiementMapper paiementMapper;

    public PaiementService(PaiementRepository paiementRepository,
                           ContratRepository contratRepository,
                           PaiementMapper paiementMapper) {
        this.paiementRepository = paiementRepository;
        this.contratRepository = contratRepository;
        this.paiementMapper = paiementMapper;
    }

    @Override
    @Transactional
    public PaiementResponseDTO addPaiement(PaiementRequestDTO dto) {
        Paiement paiement = paiementMapper.toEntity(dto);
        applyRelations(paiement, dto);
        return paiementMapper.toDto(paiementRepository.save(paiement));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaiementResponseDTO> getAllPaiements() {
        return paiementRepository.findAll().stream()
                .map(paiementMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PaiementResponseDTO getPaiementById(Long id) {
        return paiementMapper.toDto(findPaiementOrThrow(id));
    }

    @Override
    @Transactional
    public PaiementResponseDTO updatePaiement(Long id, PaiementRequestDTO dto) {
        Paiement paiement = findPaiementOrThrow(id);
        paiementMapper.updateEntity(paiement, dto);
        applyRelations(paiement, dto);
        return paiementMapper.toDto(paiementRepository.save(paiement));
    }

    @Override
    @Transactional
    public void deletePaiement(Long id) {
        if (!paiementRepository.existsById(id)) {
            throw new EntityNotFoundException("Paiement introuvable : " + id);
        }
        paiementRepository.deleteById(id);
    }

    private void applyRelations(Paiement paiement, PaiementRequestDTO dto) {
        if (dto.idContrat() != null) {
            paiement.setContrat(contratRepository.findById(dto.idContrat())
                    .orElseThrow(() -> new EntityNotFoundException("Contrat introuvable : " + dto.idContrat())));
        }
    }

    private Paiement findPaiementOrThrow(Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paiement introuvable : " + id));
    }
}
