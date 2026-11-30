package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ContratRequestDTO;
import tn.esprit.autoloc.dto.ContratResponseDTO;
import tn.esprit.autoloc.mapper.ContratMapper;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.repository.ReservationRepository;

import java.util.List;

@Service
public class ContratService implements IContratService {

    private final ContratRepository contratRepository;
    private final ReservationRepository reservationRepository;
    private final ContratMapper contratMapper;

    public ContratService(ContratRepository contratRepository,
                          ReservationRepository reservationRepository,
                          ContratMapper contratMapper) {
        this.contratRepository = contratRepository;
        this.reservationRepository = reservationRepository;
        this.contratMapper = contratMapper;
    }

    @Override
    @Transactional
    public ContratResponseDTO addContrat(ContratRequestDTO dto) {
        Contrat contrat = contratMapper.toEntity(dto);
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContratResponseDTO> getAllContrats() {
        return contratRepository.findAll().stream()
                .map(contratMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ContratResponseDTO getContratById(Long id) {
        return contratMapper.toDto(findContratOrThrow(id));
    }

    @Override
    @Transactional
    public ContratResponseDTO updateContrat(Long id, ContratRequestDTO dto) {
        Contrat contrat = findContratOrThrow(id);
        contratMapper.updateEntity(contrat, dto);
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    @Transactional
    public void deleteContrat(Long id) {
        if (!contratRepository.existsById(id)) {
            throw new EntityNotFoundException("Contrat introuvable : " + id);
        }
        contratRepository.deleteById(id);
    }

    @Override
    @Transactional
    public ContratResponseDTO affecterContratAReservation(Long idContrat, Long idReservation) {
        Contrat contrat = findContratOrThrow(idContrat);
        Reservation reservation = reservationRepository.findById(idReservation)
                .orElseThrow(() -> new EntityNotFoundException("Reservation introuvable : " + idReservation));
        contrat.setReservation(reservation);   // Contrat = côté propriétaire
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    @Transactional
    public void desaffecterContratDeReservation(Long idContrat) {
        Contrat contrat = findContratOrThrow(idContrat);
        contrat.setReservation(null);
        contratRepository.save(contrat);
    }

    private Contrat findContratOrThrow(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contrat introuvable : " + id));
    }
}
