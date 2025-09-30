package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.servico;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.BoletimFurtoVeiculo;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.BoletimPersistenciaDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.BoletimVisualizacaoDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.PartesPersistenciaDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.VeiculoPersistenciaDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.persistencia.BoletimRepository;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.persistencia.ParteRepository;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.persistencia.VeiculoRepository;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.servico.utils.ConversorPersistenciaVisualizacao;

@Service
public class BoletimService {
	
	@Autowired
	private BoletimRepository boletimRepository;
	
	@Autowired
	private VeiculoRepository veiculoRepository;
	
	@Autowired
	private ParteRepository parteRepository;
	
	@Autowired
	private ConversorPersistenciaVisualizacao conversor;
	
	
	public void gravarBoletim(BoletimFurtoVeiculo boletim) {
		String idB = UUID.randomUUID().toString();
		String idV = UUID.randomUUID().toString();
		String idP = UUID.randomUUID().toString();
		
		BoletimPersistenciaDTO boletimDto = new BoletimPersistenciaDTO(boletim);
		boletimDto.setId(idB);
		
		VeiculoPersistenciaDTO veiculoDto = new VeiculoPersistenciaDTO(boletim.getVeiculoFurtado());
		veiculoDto.setId(idV);
		
		PartesPersistenciaDTO parteDto = new PartesPersistenciaDTO(boletim.getParte());
		parteDto.setId(idP);
		
		boletimDto.setParteId(idP);;
		boletimDto.setVeiculoFurtadoId(idV);
		
		parteDto.setBoletimId(idB);
		veiculoDto.setBoletimId(idB);
		
		boletimRepository.save(boletimDto);
		veiculoRepository.save(veiculoDto);
		parteRepository.save(parteDto);
	}
	
	public boolean atualizarBoletim(String id, BoletimFurtoVeiculo boletim) {
	    BoletimPersistenciaDTO boletimDto = boletimRepository.findById(id).orElse(null);

	    if (boletimDto == null) {
	        return false; 
	    }

	    boletimDto.setDataOcorrencia(boletim.getDataOcorrencia());
	    boletimDto.setPeriodoOcorrencia(boletim.getPeriodoOcorrencia());
	    boletimDto.setLocalOcorrencia(boletim.getLocalOcorrencia());

	    VeiculoPersistenciaDTO veiculoDto = veiculoRepository.findByBoletimId(id);


	    veiculoDto.atualizarCom(boletim.getVeiculoFurtado()); 
	    veiculoDto.setBoletimId(id);

	    
	    PartesPersistenciaDTO parteDto = parteRepository.findByBoletimId(id);

	    parteDto.atualizarCom(boletim.getParte()); 
	    parteDto.setBoletimId(id);

	    boletimRepository.save(boletimDto);
	    veiculoRepository.save(veiculoDto);
	    parteRepository.save(parteDto);

	    return true;
	}
	
	
	public boolean excluirBoletim(String id) {
	    BoletimPersistenciaDTO existente = boletimRepository.findById(id).orElse(null);

	    if (existente == null) {
	        return false;
	    }

	    boletimRepository.deleteById(id);

	    VeiculoPersistenciaDTO veiculo = veiculoRepository.findByBoletimId(id);
	    veiculoRepository.delete(veiculo);

	    PartesPersistenciaDTO parte = parteRepository.findByBoletimId(id);
	    parteRepository.delete(parte);

	    return true;
	}
	

	
	public List<BoletimVisualizacaoDTO> listarBoletins() {
		
		List<BoletimPersistenciaDTO> boletinsB = boletimRepository.findAll();
		
		return conversor.converterBoletimPersistenciaVisualizacao(boletinsB);
	}
	
	public BoletimVisualizacaoDTO listarPorId(String id) {
		BoletimPersistenciaDTO boletimP = boletimRepository.findById(id).orElse(null);
		
		return conversor.converterBoletimPersistenciaVisualizacao(boletimP);
	}

	public List<BoletimVisualizacaoDTO> listarPorCidade(String cidade) {
	    List<BoletimPersistenciaDTO> boletinsB = boletimRepository.findByLocalOcorrencia_Cidade(cidade);

	    return conversor.converterBoletimPersistenciaVisualizacao(boletinsB);
	}
	
	public List<BoletimVisualizacaoDTO> listarPorPeriodo(String periodo) {
	    List<BoletimPersistenciaDTO> boletinsB = boletimRepository.findByPeriodoOcorrencia(periodo);
	    
	    return conversor.converterBoletimPersistenciaVisualizacao(boletinsB);
	}


	
	
	
	
}
