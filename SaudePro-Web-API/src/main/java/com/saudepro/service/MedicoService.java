package com.saudepro.service;

import com.saudepro.dtos.MedicoRequestDTO;
import com.saudepro.dtos.MedicoResponseDTO;
import com.saudepro.entity.MedicoEntity;
import com.saudepro.exception.ElementAlreadyExistsException;
import com.saudepro.exception.ElementNotFoundException;
import com.saudepro.repository.MedicoRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author bruno-teixeira
 */
@Service
public class MedicoService {
    
    private final MedicoRepository repository;
    
    public MedicoService(MedicoRepository mr){
	this.repository = mr;
    }
    
    // Listando todos os medicos
    @Transactional(readOnly = true)
    public List<MedicoResponseDTO> listAllMedicos(){
	return repository.findAll()
		.stream()
		.map(MedicoResponseDTO::new)
		.toList();
    }
    
    // Criando novo medico
    @Transactional
    public MedicoResponseDTO createNewMedico(MedicoRequestDTO dTO){
	
	if(repository.existsByCrm(dTO.crm())){
	    throw new ElementAlreadyExistsException("Já existe um medico com este crm!");
	}
	
	MedicoEntity entity = new MedicoEntity();
	
	entity.setNome(dTO.nome());
	entity.setSobreNome(dTO.sobreNome());
	entity.setSexo(dTO.sexo());
	entity.setEspecialidade(dTO.especialidade());
	entity.setCrm(dTO.crm());
	entity.setTelefone(dTO.telefone());
	entity.setEmail(dTO.email());
	
	MedicoEntity newMedico = repository.save(entity);
	
	return new MedicoResponseDTO(newMedico);
	
    }
    
    // Atualizar medico pelo ID
    @Transactional
    public MedicoResponseDTO updateMedico(UUID id, MedicoRequestDTO dTO){
	MedicoEntity entity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Medico não encontrado para atualização!"));
	
	if(repository.existsByCrm(dTO.crm()) && !entity.getCrm().equalsIgnoreCase(dTO.crm())){
	    throw new ElementAlreadyExistsException("Este crm já está em uso por outro medico!");
	}
	
	entity.setNome(dTO.nome());
	entity.setSobreNome(dTO.sobreNome());
	entity.setSexo(dTO.sexo());
	entity.setEspecialidade(dTO.especialidade());
	entity.setCrm(dTO.crm());
	entity.setTelefone(dTO.telefone());
	entity.setEmail(dTO.email());
	
	MedicoEntity upMedico = repository.save(entity);
	
	return new MedicoResponseDTO(upMedico);
	
    }
    
    // Buscando o medico pelo ID
    @Transactional(readOnly = true)
    public MedicoResponseDTO searchMedicoById(UUID id){
	MedicoEntity entity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Medico não encontrado!"));
	
	return new MedicoResponseDTO(entity);
    }
    
    // Deletando o medico pelo id
    @Transactional
    public MedicoResponseDTO deleteMedicoById(UUID id){
	MedicoEntity entity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Medico não encontrado para ser deletado!"));
	
	repository.delete(entity);
	
	return new MedicoResponseDTO(entity);
    }
}
