package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.servico;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.VeiculoPersistenciaDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.VeiculoVisualizacaoDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.persistencia.VeiculoRepository;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.servico.utils.ConversorPersistenciaVisualizacao;

@Service
public class VeiculoService {
	
	@Autowired
	private VeiculoRepository veiculoRepository;
	
	@Autowired
	private ConversorPersistenciaVisualizacao conversor;

	
	public List<VeiculoVisualizacaoDTO> listarVeiculos(){
		List<VeiculoPersistenciaDTO> veiculosP = veiculoRepository.findAll();
		
		return conversor.converterVeiculoPersistenciaVisualizacao(veiculosP);
	}
	
	public List<VeiculoVisualizacaoDTO> listarPorPlaca(String placa) {
        List<VeiculoPersistenciaDTO> veiculosP = veiculoRepository.findByEmplacamento_Placa(placa);
        return conversor.converterVeiculoPersistenciaVisualizacao(veiculosP);
    }

    public List<VeiculoVisualizacaoDTO> listarPorCor(String cor) {
        List<VeiculoPersistenciaDTO> veiculosP = veiculoRepository.findByCor(cor);
        return conversor.converterVeiculoPersistenciaVisualizacao(veiculosP);
    }

    public List<VeiculoVisualizacaoDTO> listarPorTipo(String tipo) {
        List<VeiculoPersistenciaDTO> veiculosP = veiculoRepository.findByTipoVeiculo(tipo);
        return conversor.converterVeiculoPersistenciaVisualizacao(veiculosP);
    }
}
