package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.ClientRequestDTO;
import tn.esprit.autoloc.dto.ClientResponseDTO;

import java.util.List;

public interface IClientService {
    ClientResponseDTO addClient(ClientRequestDTO dto);
    List<ClientResponseDTO> getAllClients();
    ClientResponseDTO getClientById(Long id);
    ClientResponseDTO updateClient(Long id, ClientRequestDTO dto);
    void deleteClient(Long id);
}
