package com.saudepro.repository;

import com.saudepro.entity.ConsultaEntity;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author bruno-teixeira
 */
@Repository
public interface ConsultaRepository extends JpaRepository<ConsultaEntity, UUID>{
    
    // para checar se o medico tem o horario agendado 
    boolean existsByMedicoIdAndDataHora(UUID medicoId, LocalDateTime dataHora);
    
    // para checar se a consulta possui o id 
    boolean existsByMedicoIdAndDataHoraAndIdNot(UUID medicoId, LocalDateTime dataHora, UUID idConsultaAtual);
    
}
