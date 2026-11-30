package tn.esprit.autoloc.service;

import tn.esprit.autoloc.dto.EmployeRequestDTO;
import tn.esprit.autoloc.dto.EmployeResponseDTO;

import java.util.List;

public interface IEmployeService {
    EmployeResponseDTO addEmploye(EmployeRequestDTO dto);
    List<EmployeResponseDTO> getAllEmployes();
    EmployeResponseDTO getEmployeById(Long id);
    EmployeResponseDTO updateEmploye(Long id, EmployeRequestDTO dto);
    void deleteEmploye(Long id);
}
