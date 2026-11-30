package com.saudepro.service;

import com.saudepro.dtos.PacienteRequestDTO;
import com.saudepro.dtos.PacienteResponseDTO;
import com.saudepro.entity.PacienteEntity;
import com.saudepro.exception.BusinessException;
import com.saudepro.exception.ElementAlreadyExistsException;
import com.saudepro.exception.ElementNotFoundException;
import com.saudepro.repository.PacienteRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author bruno-teixeira
 */

@Service
public class PacienteService {
    
    
    private final PacienteRepository repository;
    private final PasswordEncoder passwordEncoder;
    
    public PacienteService(PacienteRepository pr, PasswordEncoder encoder){
	this.repository = pr;
	this.passwordEncoder = encoder;
    }
    
    // Listando todos os pacientes
    @Transactional(readOnly = true)
    public List<PacienteResponseDTO> listAllPacientes(){
	return repository.findAll()
		.stream()
		.map(PacienteResponseDTO::new)
		.toList();
    }
    
    // Criando novo paciente
    @Transactional
    public PacienteResponseDTO createNewPaciente(PacienteRequestDTO requestDTO){
	
	// condiçoes de checagem
	if(repository.existsByCpf(requestDTO.cpf())){
	    throw new ElementAlreadyExistsException("Já existe um paciente com este cpf!");
	}
	
	if(repository.existsByLogin(requestDTO.login())){
	    throw new ElementAlreadyExistsException("Já existe um paciente com este login!");
	}
	
	if(requestDTO.dataNascimento().isAfter(LocalDate.now())){
	    throw new BusinessException("Data de nascimento inválida.");
	}
	
	PacienteEntity pacienteEntity = new PacienteEntity();
	
	pacienteEntity.setNome(requestDTO.nome());
	pacienteEntity.setSobreNome(requestDTO.sobreNome());
	pacienteEntity.setCpf(requestDTO.cpf());
	
	pacienteEntity.setDataNascimento(requestDTO.dataNascimento());
	
	pacienteEntity.setSexo(requestDTO.sexo());
	pacienteEntity.setLogin(requestDTO.login());
	
	// criptografando a senha
	String encryptedPassword = passwordEncoder.encode(requestDTO.senha());
	pacienteEntity.setSenha(encryptedPassword);
	
	pacienteEntity.setTelefone(requestDTO.telefone());
	pacienteEntity.setEmail(requestDTO.email());
	pacienteEntity.setObservacoes(requestDTO.observacoes());
	
	PacienteEntity newPaciente = repository.save(pacienteEntity);
	
	return new PacienteResponseDTO(newPaciente);
    }
    
    // Atualizar paciente pelo ID
    @Transactional
    public PacienteResponseDTO updatePaciente(UUID id, PacienteRequestDTO requestDTO){
	
	PacienteEntity entity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Paciente não encontrado para atualização!"));

	if(repository.existsByCpf(requestDTO.cpf()) && !entity.getCpf().equalsIgnoreCase(requestDTO.cpf())){
	    throw new ElementAlreadyExistsException("Este cpf já está em uso por outro paciente!");
	}
	
	if(repository.existsByLogin(requestDTO.login()) && !entity.getLogin().equalsIgnoreCase(requestDTO.login())){
	    throw new ElementAlreadyExistsException("Este login já está em uso por outro paciente!");
	}
	
	if(requestDTO.dataNascimento().isAfter(LocalDate.now())){
	    throw new BusinessException("Data de nascimento inválida.");
	}
	
	entity.setNome(requestDTO.nome());
	entity.setSobreNome(requestDTO.sobreNome());
	entity.setCpf(requestDTO.cpf());
	
	entity.setDataNascimento(requestDTO.dataNascimento());
	
	entity.setSexo(requestDTO.sexo());
	entity.setLogin(requestDTO.login());
	
	// criptografando a senha
	String encryptedPassword = passwordEncoder.encode(requestDTO.senha());
	entity.setSenha(encryptedPassword);
	
	entity.setTelefone(requestDTO.telefone());
	entity.setEmail(requestDTO.email());
	entity.setObservacoes(requestDTO.observacoes());
	
	PacienteEntity upPaciente = repository.save(entity);
	
	return new PacienteResponseDTO(upPaciente);
	
    }
    
    // Buscando o paciente pelo ID
    @Transactional(readOnly = true)
    public PacienteResponseDTO searchPacienteById(UUID id){
	PacienteEntity entity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Paciente não encontrado!"));
	
	return new PacienteResponseDTO(entity);
    }
    
    // Deletando o paciente pelo id
    @Transactional
    public PacienteResponseDTO deletePacienteById(UUID id){
	PacienteEntity entity = repository.findById(id)
		.orElseThrow(() -> new ElementNotFoundException("Paciente não encontrado para ser deletado!"));
	
	repository.delete(entity);
	
	return new PacienteResponseDTO(entity);
    }
}
