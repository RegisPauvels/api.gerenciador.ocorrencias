package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.persistencia;



import org.springframework.data.mongodb.repository.MongoRepository;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.PartesPersistenciaDTO;

public interface ParteRepository extends MongoRepository<PartesPersistenciaDTO, String>{
	public PartesPersistenciaDTO findByBoletimId(String boletimId);
}
