package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.persistencia;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.BoletimPersistenciaDTO;

public interface BoletimRepository extends MongoRepository<BoletimPersistenciaDTO, String>{

    List<BoletimPersistenciaDTO> findByLocalOcorrencia_Cidade(String cidade);

    List<BoletimPersistenciaDTO> findByPeriodoOcorrencia(String periodoOcorrencia);

    List<BoletimPersistenciaDTO> findByDataOcorrenciaBetween(LocalDate inicio, LocalDate fim);
}
