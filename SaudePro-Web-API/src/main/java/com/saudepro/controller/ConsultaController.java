package com.saudepro.controller;

import com.saudepro.dtos.ConsultaRequestDTO;
import com.saudepro.dtos.ConsultaResponseDTO;
import com.saudepro.service.ConsultaService;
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
@RequestMapping("/consultas")
public class ConsultaController {
    
    
    private final ConsultaService service;
    
    public ConsultaController(ConsultaService cs){
	this.service = cs;
    }
    
    // GET Lista as consulta
    @GetMapping
    public ResponseEntity<List<ConsultaResponseDTO>> allConsultas(){
	List<ConsultaResponseDTO> responseDTOs = service.listAllConsulta();
	
	return ResponseEntity.ok(responseDTOs);
    }
    
    // POST Criar nova consulta 
    @PostMapping
    public ResponseEntity<ConsultaResponseDTO> createConsulta(@RequestBody @Valid ConsultaRequestDTO requestDTO){
	ConsultaResponseDTO  responseDTO = service.createNewConsulta(requestDTO);
	
	return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
    
    // PUT atualizar consulta por ID
    @PutMapping("/{id}")
    public ResponseEntity<ConsultaResponseDTO> updateConsulta(@PathVariable UUID id, @RequestBody @Valid ConsultaRequestDTO requestDTO){
	ConsultaResponseDTO responseDTO = service.updateConsulta(id, requestDTO);
	
	return ResponseEntity.ok(responseDTO);
    }
    
    // GET buscar consulta por ID
    @GetMapping("/{id}")
    public ResponseEntity<ConsultaResponseDTO> getConsultaById(@PathVariable UUID id){
	ConsultaResponseDTO responseDTO = service.searchConsultaById(id);
	
	return ResponseEntity.ok(responseDTO);
    }
    
    // DELETE deletando a consulta por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<ConsultaResponseDTO> deleteConsultaById(@PathVariable UUID id){
	ConsultaResponseDTO responseDTO = service.deleteConsultaById(id);
	
	return ResponseEntity.ok(responseDTO);
    }
    
}
