package com.saudepro.controller;

import com.saudepro.dtos.MedicoRequestDTO;
import com.saudepro.dtos.MedicoResponseDTO;
import com.saudepro.service.MedicoService;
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
@RequestMapping("/medicos")
public class MedicoController {
    
    
    private final MedicoService service;

    public MedicoController(MedicoService ms){
	this.service = ms;
    }
    
    // GET Lista os medicos
    @GetMapping
    public ResponseEntity<List<MedicoResponseDTO>> allMedicos(){
	List<MedicoResponseDTO> responseDTOs = service.listAllMedicos();
	
	return ResponseEntity.ok(responseDTOs);
    }
    
    // POST Criar novo medico
    @PostMapping
    public ResponseEntity<MedicoResponseDTO> createMedico(@RequestBody @Valid MedicoRequestDTO requestDTO){
	MedicoResponseDTO responseDTO = service.createNewMedico(requestDTO);
	
	return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
    
    // PUT atualizar medico
    @PutMapping("/{id}")
    public ResponseEntity<MedicoResponseDTO> updateMedico(@PathVariable UUID id, @RequestBody @Valid MedicoRequestDTO mrdto){
	MedicoResponseDTO responseDTO = service.updateMedico(id, mrdto);
	
	return ResponseEntity.ok(responseDTO);
    }
    
    // GET buscar medico por ID
    @GetMapping("/{id}")
    public ResponseEntity<MedicoResponseDTO> getMedicoById(@PathVariable UUID id){
	MedicoResponseDTO responseDTO = service.searchMedicoById(id);
	
	return ResponseEntity.ok(responseDTO);
    }
    
    // DELETE deletando o medico por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<MedicoResponseDTO> deleteMedicoById(@PathVariable UUID id){
	MedicoResponseDTO responseDTO = service.deleteMedicoById(id);
	
	return ResponseEntity.ok(responseDTO);
    }
}
