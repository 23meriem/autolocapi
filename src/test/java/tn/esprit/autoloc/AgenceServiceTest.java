package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.AgenceRequestDTO;
import tn.esprit.autoloc.dto.AgenceResponseDTO;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitaires d'AgenceService (sans base de données) :
 * les repositories et le mapper sont simulés avec Mockito.
 */
@ExtendWith(MockitoExtension.class)
class AgenceServiceTest {

    @Mock
    private AgenceRepository agenceRepository;

    @Mock
    private VehiculeRepository vehiculeRepository;

    @Mock
    private AgenceMapper agenceMapper;

    @InjectMocks
    private AgenceService agenceService;

    // ---------- addAgence ----------

    @Test
    void addAgence_doitSauvegarderEtRetournerLeDto() {
        AgenceRequestDTO request = mock(AgenceRequestDTO.class);
        AgenceResponseDTO response = mock(AgenceResponseDTO.class);
        Agence agence = mock(Agence.class);

        when(agenceMapper.toEntity(request)).thenReturn(agence);
        when(agenceRepository.save(agence)).thenReturn(agence);
        when(agenceMapper.toDto(agence)).thenReturn(response);

        AgenceResponseDTO result = agenceService.addAgence(request);

        assertSame(response, result);
        verify(agenceRepository).save(agence);
    }

    // ---------- getAllAgences ----------

    @Test
    void getAllAgences_doitRetournerToutesLesAgences() {
        Agence a1 = mock(Agence.class);
        Agence a2 = mock(Agence.class);
        when(agenceRepository.findAll()).thenReturn(List.of(a1, a2));
        when(agenceMapper.toDto(any(Agence.class))).thenReturn(mock(AgenceResponseDTO.class));

        List<AgenceResponseDTO> result = agenceService.getAllAgences();

        assertEquals(2, result.size());
        verify(agenceMapper, times(2)).toDto(any(Agence.class));
    }

    @Test
    void getAllAgences_listeVide() {
        when(agenceRepository.findAll()).thenReturn(List.of());

        assertTrue(agenceService.getAllAgences().isEmpty());
    }

    // ---------- getAgenceById ----------

    @Test
    void getAgenceById_trouvee() {
        Agence agence = mock(Agence.class);
        AgenceResponseDTO response = mock(AgenceResponseDTO.class);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));
        when(agenceMapper.toDto(agence)).thenReturn(response);

        assertSame(response, agenceService.getAgenceById(1L));
    }

    @Test
    void getAgenceById_introuvable_doitLeverException() {
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class,
                () -> agenceService.getAgenceById(99L));
        assertTrue(ex.getMessage().contains("99"));
    }

    // ---------- updateAgence ----------

    @Test
    void updateAgence_doitMettreAJourEtSauvegarder() {
        AgenceRequestDTO request = mock(AgenceRequestDTO.class);
        AgenceResponseDTO response = mock(AgenceResponseDTO.class);
        Agence agence = mock(Agence.class);

        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));
        when(agenceRepository.save(agence)).thenReturn(agence);
        when(agenceMapper.toDto(agence)).thenReturn(response);

        AgenceResponseDTO result = agenceService.updateAgence(1L, request);

        assertSame(response, result);
        verify(agenceMapper).updateEntity(agence, request);
        verify(agenceRepository).save(agence);
    }

    @Test
    void updateAgence_introuvable_doitLeverException() {
        when(agenceRepository.findById(5L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> agenceService.updateAgence(5L, mock(AgenceRequestDTO.class)));
        verify(agenceRepository, never()).save(any());
    }

    // ---------- deleteAgence ----------

    @Test
    void deleteAgence_existante_doitSupprimer() {
        when(agenceRepository.existsById(1L)).thenReturn(true);

        agenceService.deleteAgence(1L);

        verify(agenceRepository).deleteById(1L);
    }

    @Test
    void deleteAgence_introuvable_doitLeverException() {
        when(agenceRepository.existsById(7L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> agenceService.deleteAgence(7L));
        verify(agenceRepository, never()).deleteById(any());
    }

    // ---------- affecterVehiculeAAgence ----------

    @Test
    void affecterVehiculeAAgence_doitAffecterLeVehicule() {
        Agence agence = mock(Agence.class);
        Vehicule vehicule = mock(Vehicule.class);
        AgenceResponseDTO response = mock(AgenceResponseDTO.class);

        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));
        when(vehiculeRepository.findById(10L)).thenReturn(Optional.of(vehicule));
        when(agenceMapper.toDto(agence)).thenReturn(response);

        AgenceResponseDTO result = agenceService.affecterVehiculeAAgence(1L, 10L);

        assertSame(response, result);
        verify(vehicule).setAgence(agence);
        verify(vehiculeRepository).save(vehicule);
    }

    @Test
    void affecterVehiculeAAgence_vehiculeIntrouvable_doitLeverException() {
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(mock(Agence.class)));
        when(vehiculeRepository.findById(10L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> agenceService.affecterVehiculeAAgence(1L, 10L));
        verify(vehiculeRepository, never()).save(any());
    }

    @Test
    void affecterVehiculeAAgence_agenceIntrouvable_doitLeverException() {
        when(agenceRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> agenceService.affecterVehiculeAAgence(1L, 10L));
        verifyNoInteractions(vehiculeRepository);
    }
}
