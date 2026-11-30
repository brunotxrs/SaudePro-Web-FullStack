package com.saudepro.service;

import com.saudepro.dtos.DisponibilidadeRequestDTO;
import com.saudepro.dtos.DisponibilidadeResponseDTO;
import com.saudepro.entity.DisponibilidadeEntity;
import com.saudepro.entity.MedicoEntity;
import com.saudepro.exception.BusinessException;
import com.saudepro.exception.ElementNotFoundException;
import com.saudepro.repository.DisponibilidadeRepository;
import com.saudepro.repository.MedicoRepository;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author bruno-teixeira
 */
@Service
public class DisponibilidadeService {
    
    private final DisponibilidadeRepository repository;
    private final MedicoRepository medicoRepository;
    
    public DisponibilidadeService(DisponibilidadeRepository dr, MedicoRepository mr){
	this.repository = dr;
	this.medicoRepository = mr;
    }
    
    // Listando todas as disponibilidade
    @Transactional(readOnly = true)
    public List<DisponibilidadeResponseDTO> listAllDisponibilidade(){
	return repository.findAll()
		.stream()
		.map(DisponibilidadeResponseDTO::new)
		.toList();
    }
    
    // Criando nova disponibilidade
    @Transactional
    public DisponibilidadeResponseDTO createNewDisponibilidade(DisponibilidadeRequestDTO dTO){
	MedicoEntity me = medicoRepository
		.findById(dTO.medicoId())
		.orElseThrow(() -> new ElementNotFoundException("Médico não encontrado!"));
	
	LocalTime abertura = LocalTime.of(8, 0);
	LocalTime fechamento = LocalTime.of(18, 0);
	
	if(dTO.horaInicio().isBefore(abertura)|| dTO.horaFim().isAfter(fechamento)){
	    throw new BusinessException("A clínica atende apenas das 08:00 às 18:00.");
	}
	
	if(dTO.diaSemana() == DayOfWeek.SATURDAY || dTO.diaSemana() == DayOfWeek.SUNDAY){
	    throw new BusinessException("A clínica não atende aos finais de semana.");
	}
	
	DisponibilidadeEntity entity = new DisponibilidadeEntity();
	entity.setMedico(me);
	entity.setHoraInicio(dTO.horaInicio());
	entity.setHoraFim(dTO.horaFim());
	entity.setDiaSemana(dTO.diaSemana());
	
	
	DisponibilidadeEntity newDisponibilidade = repository.save(entity);
	
	return new DisponibilidadeResponseDTO(newDisponibilidade);
    }
    
    // Atualizar a disponibilidade por ID
    @Transactional
    public DisponibilidadeResponseDTO updateDisponibilidade(UUID id, DisponibilidadeRequestDTO dTO){
	DisponibilidadeEntity entity= repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Disponibilidade não encontrado para atualização!"));
	
	MedicoEntity me = medicoRepository.findById(dTO.medicoId())
		.orElseThrow(() -> new ElementNotFoundException("Médico não encontrado!"));
	
	LocalTime abertura = LocalTime.of(8, 0);
	LocalTime fechamento = LocalTime.of(18, 0);
	
	if(dTO.horaInicio().isBefore(abertura)|| dTO.horaFim().isAfter(fechamento)){
	    throw new BusinessException("A clínica atende apenas das 08:00 às 18:00.");
	}
	
	if(dTO.diaSemana() == DayOfWeek.SATURDAY || dTO.diaSemana() == DayOfWeek.SUNDAY){
	    throw new BusinessException("A clínica não atende aos finais de semana.");
	}
	
	entity.setMedico(me);
	entity.setHoraInicio(dTO.horaInicio());
	entity.setHoraFim(dTO.horaFim());
	entity.setDiaSemana(dTO.diaSemana());
	
	DisponibilidadeEntity upDisponibilidade = repository.save(entity);
	
	return new DisponibilidadeResponseDTO(upDisponibilidade);
    }
    
    // Buscando a disponibilidade pelo ID
    @Transactional(readOnly = true)
    public DisponibilidadeResponseDTO searchDisponibilidadeById(UUID id){
	DisponibilidadeEntity entity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Disponibilidade não encontrada!"));
	
	return new DisponibilidadeResponseDTO(entity);
    }
    
    // Deletando a disponibilidade pelo ID
    @Transactional
    public DisponibilidadeResponseDTO deleteDisponibilidadeById(UUID id){
	DisponibilidadeEntity entity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Disponibilidade não encontrada para ser deletado!"));
	
	repository.delete(entity);
	
	return new DisponibilidadeResponseDTO(entity);
    }
}
