package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.EmployeRequestDTO;
import tn.esprit.autoloc.dto.EmployeResponseDTO;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
public class EmployeController {

    private final IEmployeService employeService;

    public EmployeController(IEmployeService employeService) {
        this.employeService = employeService;
    }

    @PostMapping
    public EmployeResponseDTO addEmploye(@Valid @RequestBody EmployeRequestDTO dto) {
        return employeService.addEmploye(dto);
    }

    @GetMapping
    public List<EmployeResponseDTO> getAllEmployes() {
        return employeService.getAllEmployes();
    }

    @GetMapping("/{id}")
    public EmployeResponseDTO getEmployeById(@PathVariable("id") Long id) {
        return employeService.getEmployeById(id);
    }

    @PutMapping("/{id}")
    public EmployeResponseDTO updateEmploye(@PathVariable("id") Long id,
                                            @Valid @RequestBody EmployeRequestDTO dto) {
        return employeService.updateEmploye(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteEmploye(@PathVariable("id") Long id) {
        employeService.deleteEmploye(id);
    }
}
