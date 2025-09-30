package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo;

import java.time.LocalDate;


public class BoletimFurtoVeiculo {
	private String id;
	private LocalDate dataOcorrencia;
	private String periodoOcorrencia;
	private Parte parte;
	private Endereco localOcorrencia;
	private Veiculo veiculoFurtado;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public LocalDate getDataOcorrencia() {
		return dataOcorrencia;
	}
	public void setDataOcorrencia(LocalDate dataOcorrencia) {
		this.dataOcorrencia = dataOcorrencia;
	}
	
	
	public String getPeriodoOcorrencia() {
		return periodoOcorrencia;
	}
	public void setPeriodoOcorrencia(String periodoOcorrencia) {
		this.periodoOcorrencia = periodoOcorrencia;
	}
	public Parte getParte() {
		return parte;
	}
	public void setParte(Parte parte) {
		this.parte = parte;
	}
	public Endereco getLocalOcorrencia() {
		return localOcorrencia;
	}
	public void setLocalOcorrencia(Endereco localOcorrencia) {
		this.localOcorrencia = localOcorrencia;
	}
	public Veiculo getVeiculoFurtado() {
		return veiculoFurtado;
	}
	public void setVeiculoFurtado(Veiculo veiculoFurtado) {
		this.veiculoFurtado = veiculoFurtado;
	}
	
	
}
