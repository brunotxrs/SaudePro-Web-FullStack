package com.saudepro.controller;

import com.saudepro.dtos.PacienteRequestDTO;
import com.saudepro.dtos.PacienteResponseDTO;
import com.saudepro.service.PacienteService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author bruno-teixeira
 */
@RestController
@RequestMapping("/pacientes")
public class PacienteController {
    
    private final PacienteService service;
    
    public PacienteController(PacienteService pacienteService){
	
	this.service = pacienteService;
    }
    
    // GET Lista os pacientes
    @GetMapping
    public ResponseEntity<List<PacienteResponseDTO>> allPacientes(){
	List<PacienteResponseDTO> responseDTOs = service.listAllPacientes();
	
	return ResponseEntity.ok(responseDTOs);
    }
    
    // POST Criar novo paciente 
    @PostMapping
    public ResponseEntity<PacienteResponseDTO> createPaciente(@RequestBody @Valid PacienteRequestDTO requestDTO){
	PacienteResponseDTO responseDTO = service.createNewPaciente(requestDTO);
	
	return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
    
    // PUT atualizar paciente
    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> updatePaciente(@PathVariable UUID id, @RequestBody @Valid PacienteRequestDTO requestDTO){
	PacienteResponseDTO responseDTO = service.updatePaciente(id, requestDTO);
	
	return ResponseEntity.ok(responseDTO);
    }
    
    // GET buscar paciente por ID
    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> getPacienteById(@PathVariable UUID id){
	PacienteResponseDTO responseDTO = service.searchPacienteById(id);
	
	return ResponseEntity.ok(responseDTO);
    }
    
    // DELETE deletando o paciente por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> deletePacienteById(@PathVariable UUID id){
	PacienteResponseDTO responseDTO = service.deletePacienteById(id);
	
	return ResponseEntity.ok(responseDTO);
    }
    
}
