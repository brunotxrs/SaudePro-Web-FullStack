package com.saudepro.service;

import com.saudepro.dtos.ConsultaRequestDTO;
import com.saudepro.dtos.ConsultaResponseDTO;
import com.saudepro.entity.ConsultaEntity;
import com.saudepro.entity.MedicoEntity;
import com.saudepro.entity.PacienteEntity;
import com.saudepro.exception.BusinessException;
import com.saudepro.exception.ElementAlreadyExistsException;
import com.saudepro.exception.ElementNotFoundException;
import com.saudepro.repository.ConsultaRepository;
import com.saudepro.repository.MedicoRepository;
import com.saudepro.repository.PacienteRepository;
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
public class ConsultaService {
    
    private final ConsultaRepository repository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;
    
    public ConsultaService(ConsultaRepository consultaRepository, MedicoRepository mr, PacienteRepository pr){
	this.repository = consultaRepository;
	this.medicoRepository = mr;
	this.pacienteRepository = pr;
    }
    
    // Listando todas as consultas
    @Transactional(readOnly = true)
    public List<ConsultaResponseDTO> listAllConsulta(){
	return repository.findAll()
		.stream().
		map(ConsultaResponseDTO::new)
		.toList();
    }
    
    // Criando nova consulta
    @Transactional
    public ConsultaResponseDTO createNewConsulta(ConsultaRequestDTO requestDTO){
	
	MedicoEntity medico = medicoRepository
		.findById(requestDTO.medicoId())
		.orElseThrow(() -> new ElementNotFoundException("Médico não encontrado!"));
	
	
	PacienteEntity paciente = pacienteRepository
		.findById(requestDTO.pacienteId())
		.orElseThrow(() -> new ElementNotFoundException("Paciente não encontrado!"));
	
	LocalTime horaDaConsulta = requestDTO.dataHora().toLocalTime();
	DayOfWeek diaDaConsulta = requestDTO.dataHora().getDayOfWeek();
	
	if(diaDaConsulta == DayOfWeek.SATURDAY || diaDaConsulta == DayOfWeek.SUNDAY){
	    throw new BusinessException("A clínica não atende aos finais de semana.");
	}
	
	LocalTime abertura = LocalTime.of(8, 0);
	LocalTime fechamento = LocalTime.of(18, 0);
	
	if(horaDaConsulta.isBefore(abertura) || horaDaConsulta.isAfter(fechamento)){
	    throw new BusinessException("A clínica atende apenas das 08:00 às 18:00.");
	}
	
	
	if(repository.existsByMedicoIdAndDataHora(medico.getId(), requestDTO.dataHora())){
	    throw new ElementAlreadyExistsException("O médico já possui uma consulta agendada para este horário!");
	}
	
	ConsultaEntity entity = new ConsultaEntity();
	entity.setMedico(medico);
	entity.setPaciente(paciente);
	entity.setDataHora(requestDTO.dataHora());
	entity.setObservacao(requestDTO.observacao());
	
	ConsultaEntity upConsulta = repository.save(entity);
	
	return new ConsultaResponseDTO(upConsulta);
    }
    
    // Atualizar a consulta por ID
    @Transactional
    public ConsultaResponseDTO updateConsulta(UUID id, ConsultaRequestDTO requestDTO){
	ConsultaEntity consultaEntity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Conulta não encontrado para atualização!"));
	
	MedicoEntity medico = medicoRepository
		.findById(requestDTO.medicoId())
		.orElseThrow(() -> new ElementNotFoundException("Médico não encontrado!"));
	
	
	PacienteEntity paciente = pacienteRepository
		.findById(requestDTO.pacienteId())
		.orElseThrow(() -> new ElementNotFoundException("Paciente não encontrado!"));
	
	LocalTime horaDaConsulta = requestDTO.dataHora().toLocalTime();
	DayOfWeek diaDaConsulta = requestDTO.dataHora().getDayOfWeek();
	
	if(diaDaConsulta == DayOfWeek.SATURDAY || diaDaConsulta == DayOfWeek.SUNDAY){
	    throw new BusinessException("A clínica não atende aos finais de semana.");
	}
	
	LocalTime abertura = LocalTime.of(8, 0);
	LocalTime fechamento = LocalTime.of(18, 0);
	
	if(horaDaConsulta.isBefore(abertura) || horaDaConsulta.isAfter(fechamento)){
	    throw new BusinessException("A clínica atende apenas das 08:00 às 18:00.");
	}
	
	if(repository.existsByMedicoIdAndDataHoraAndIdNot(medico.getId(), requestDTO.dataHora(), id)) {
	    throw new ElementAlreadyExistsException("O médico já possui outra consulta agendada para este horário!");
	}

	consultaEntity.setMedico(medico);
	consultaEntity.setPaciente(paciente);
	consultaEntity.setDataHora(requestDTO.dataHora());
	consultaEntity.setObservacao(requestDTO.observacao());

	ConsultaEntity upConsulta = repository.save(consultaEntity);

	return new ConsultaResponseDTO(upConsulta);
	
    }
    
    // Buscando a conuslta pelo ID
    @Transactional(readOnly = true)
    public ConsultaResponseDTO searchConsultaById(UUID id){
	ConsultaEntity entity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Consulta não encontrada!"));
	
	return new ConsultaResponseDTO(entity);
    }
    
    // Deletando a conuslta pelo ID
    @Transactional
    public ConsultaResponseDTO deleteConsultaById(UUID id){
	ConsultaEntity entity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Consulta não encontrada para ser deletado!"));
	
	repository.delete(entity);
	
	return new ConsultaResponseDTO(entity);
    }
}
