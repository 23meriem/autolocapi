package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.List;

@Service
public class ReservationService implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;
    private final ReservationMapper reservationMapper;

    public ReservationService(ReservationRepository reservationRepository,
                              VehiculeRepository vehiculeRepository,
                              ClientRepository clientRepository,
                              ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.clientRepository = clientRepository;
        this.reservationMapper = reservationMapper;
    }

    @Override
    @Transactional
    public ReservationResponseDTO addReservation(ReservationRequestDTO dto) {
        Reservation reservation = reservationMapper.toEntity(dto);
        applyRelations(reservation, dto);
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> getAllReservations() {
        return reservationRepository.findAll().stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ReservationResponseDTO getReservationById(Long id) {
        return reservationMapper.toDto(findReservationOrThrow(id));
    }

    @Override
    @Transactional
    public ReservationResponseDTO updateReservation(Long id, ReservationRequestDTO dto) {
        Reservation reservation = findReservationOrThrow(id);
        reservationMapper.updateEntity(reservation, dto);
        applyRelations(reservation, dto);
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    @Override
    @Transactional
    public void deleteReservation(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new EntityNotFoundException("Reservation introuvable : " + id);
        }
        reservationRepository.deleteById(id);
    }

    private void applyRelations(Reservation reservation, ReservationRequestDTO dto) {
        if (dto.idVehicule() != null) {
            reservation.setVehicule(vehiculeRepository.findById(dto.idVehicule())
                    .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + dto.idVehicule())));
        }
        if (dto.idClient() != null) {
            reservation.setClient(clientRepository.findById(dto.idClient())
                    .orElseThrow(() -> new EntityNotFoundException("Client introuvable : " + dto.idClient())));
        }
    }

    private Reservation findReservationOrThrow(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reservation introuvable : " + id));
    }
}
