package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;

import java.util.List;

public interface IReservationService {
    ReservationResponseDTO addReservation(ReservationRequestDTO dto);
    List<ReservationResponseDTO> getAllReservations();
    ReservationResponseDTO getReservationById(Long id);
    ReservationResponseDTO updateReservation(Long id, ReservationRequestDTO dto);
    void deleteReservation(Long id);
}
