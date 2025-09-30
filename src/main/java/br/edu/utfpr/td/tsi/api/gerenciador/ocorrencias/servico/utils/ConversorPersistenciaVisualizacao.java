package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.servico.utils;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.BoletimPersistenciaDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.BoletimVisualizacaoDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.VeiculoPersistenciaDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.VeiculoVisualizacaoDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.persistencia.VeiculoRepository;

@Component
public class ConversorPersistenciaVisualizacao {
	
	@Autowired
	private VeiculoRepository veiculoRepository;
	
	public List<BoletimVisualizacaoDTO> converterBoletimPersistenciaVisualizacao(List<BoletimPersistenciaDTO> boletinsP) {
		List<BoletimVisualizacaoDTO> boletinsV = new ArrayList<BoletimVisualizacaoDTO>();
		for (BoletimPersistenciaDTO boletimPersistenciaDTO : boletinsP) {
			
			BoletimVisualizacaoDTO b = new BoletimVisualizacaoDTO(boletimPersistenciaDTO);
			
			VeiculoPersistenciaDTO veiculoB = veiculoRepository.findById(boletimPersistenciaDTO.getVeiculoFurtadoId()).orElse(null);
			VeiculoVisualizacaoDTO v = new VeiculoVisualizacaoDTO(veiculoB);
			
			b.setVeiculoFurtado(v);
			
			boletinsV.add(b);
		}
		return boletinsV;
	}
	
	public BoletimVisualizacaoDTO converterBoletimPersistenciaVisualizacao(BoletimPersistenciaDTO boletimP) {
		BoletimVisualizacaoDTO b = new BoletimVisualizacaoDTO(boletimP);
		
		VeiculoPersistenciaDTO veiculoB = veiculoRepository.findById(boletimP.getVeiculoFurtadoId()).orElse(null);
		VeiculoVisualizacaoDTO v = new VeiculoVisualizacaoDTO(veiculoB);
		
		b.setVeiculoFurtado(v);
		
		return b;
	}
	
	public List<VeiculoVisualizacaoDTO> converterVeiculoPersistenciaVisualizacao(List<VeiculoPersistenciaDTO> veiculosP){
		List<VeiculoVisualizacaoDTO> veiculosV = new ArrayList<VeiculoVisualizacaoDTO>();
		for (VeiculoPersistenciaDTO veiculoVisualizacaoDTO : veiculosP) {
			VeiculoVisualizacaoDTO v = new VeiculoVisualizacaoDTO(veiculoVisualizacaoDTO);
			veiculosV.add(v);
		}
		return veiculosV;
	}
	
	
}
