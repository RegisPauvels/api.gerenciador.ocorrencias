package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.persistencia;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.VeiculoPersistenciaDTO;

public interface VeiculoRepository extends MongoRepository<VeiculoPersistenciaDTO, String>{
	
	List<VeiculoPersistenciaDTO> findByEmplacamento_Placa(String placa);

    List<VeiculoPersistenciaDTO> findByCor(String cor);

    List<VeiculoPersistenciaDTO> findByTipoVeiculo(String tipoVeiculo);
    
    VeiculoPersistenciaDTO findByBoletimId(String boletimId);

}
