package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.Emplacamento;

public class VeiculoVisualizacaoDTO {
	private Emplacamento emplacamento;
	private int anoFabricacao;
	private String cor;
	private String marca;
	private String tipoVeiculo;
	private BoletimVisualizacaoDTO envolvidoEm = new BoletimVisualizacaoDTO();
	
	public VeiculoVisualizacaoDTO(VeiculoPersistenciaDTO v) {
		this.emplacamento = v.getEmplacamento();
		this.anoFabricacao = v.getAnoFabricacao();
		this.cor = v.getCor();
		this.marca = v.getMarca();
		this.tipoVeiculo = v.getTipoVeiculo();
		this.envolvidoEm.setIdentificador(v.getBoletimId());
	}
	
	public VeiculoVisualizacaoDTO() {}
	
	
	public Emplacamento getEmplacamento() {
		return emplacamento;
	}
	public void setEmplacamento(Emplacamento emplacamento) {
		this.emplacamento = emplacamento;
	}
	public int getAnoFabricacao() {
		return anoFabricacao;
	}
	public void setAnoFabricacao(int anoFabricacao) {
		this.anoFabricacao = anoFabricacao;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getTipoVeiculo() {
		return tipoVeiculo;
	}
	public void setTipoVeiculo(String tipoVeiculo) {
		this.tipoVeiculo = tipoVeiculo;
	}
	public BoletimVisualizacaoDTO getEnvolvidoEm() {
		return envolvidoEm;
	}
	public void setEnvolvidoEm(BoletimVisualizacaoDTO envolvidoEm) {
		this.envolvidoEm = envolvidoEm;
	}
	
	
	
}
