
package com.saudepro.controller;

import com.saudepro.dtos.DisponibilidadeRequestDTO;
import com.saudepro.dtos.DisponibilidadeResponseDTO;
import com.saudepro.service.DisponibilidadeService;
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
@RequestMapping("/disponibilidades")
public class DisponibilidadeController {
    
    
    private final DisponibilidadeService service;
    
    public DisponibilidadeController(DisponibilidadeService ds){
	this.service = ds;
    }
    
    // GET Lista os Disponibilidades
    @GetMapping
    public ResponseEntity<List<DisponibilidadeResponseDTO>> allDisponibilidades(){
	List<DisponibilidadeResponseDTO> responseDTOs = service.listAllDisponibilidade();
	
	return ResponseEntity.ok(responseDTOs);
    }
    
    // POST Criar novo Disponibilidade
    @PostMapping
    public ResponseEntity<DisponibilidadeResponseDTO> createDisponibilidade(@RequestBody @Valid DisponibilidadeRequestDTO requestDTO){
	DisponibilidadeResponseDTO responseDTO = service.createNewDisponibilidade(requestDTO);
	
	return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
    
    // PUT atualizar Disponibilidade
    @PutMapping("/{id}")
    public ResponseEntity<DisponibilidadeResponseDTO> updateDisponibilidade(@PathVariable UUID id, 
	    @RequestBody @Valid DisponibilidadeRequestDTO requestDTO)
    {
	DisponibilidadeResponseDTO responseDTO = service.updateDisponibilidade(id, requestDTO);
	
	return ResponseEntity.ok(responseDTO);
    }
    
    // GET buscar Disponibilidade por ID
    @GetMapping("/{id}")
    public ResponseEntity<DisponibilidadeResponseDTO> getDisponibilidadeById(@PathVariable UUID id){
	DisponibilidadeResponseDTO responseDTO = service.searchDisponibilidadeById(id);
	
	return ResponseEntity.ok(responseDTO);
    }
    
    // DELETE deletando o Disponibilidade por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<DisponibilidadeResponseDTO> deleteDisponibilidadeById(@PathVariable UUID id){
	DisponibilidadeResponseDTO responseDTO = service.deleteDisponibilidadeById(id);
	
	return ResponseEntity.ok(responseDTO);
    }
    
}
