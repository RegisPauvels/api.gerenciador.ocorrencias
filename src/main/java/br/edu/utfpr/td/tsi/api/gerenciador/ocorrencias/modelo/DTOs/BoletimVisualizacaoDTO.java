package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs;

import java.time.format.DateTimeFormatter;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.Endereco;

public class BoletimVisualizacaoDTO {
	private String crime = "Furto (art. 155) - VEICULO";
	private String identificador;
	DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private String dataOcorrencia;
	private String periodoOcorrencia;
	private Endereco localOcorrencia;
	private VeiculoVisualizacaoDTO veiculoFurtado;
	
	public BoletimVisualizacaoDTO(BoletimPersistenciaDTO b) {
		this.identificador = b.getId();
		this.dataOcorrencia = b.getDataOcorrencia().format(format);
		this.periodoOcorrencia = b.getPeriodoOcorrencia();
		this.localOcorrencia = b.getLocalOcorrencia();
	}
	
	public BoletimVisualizacaoDTO() {}
	
	public String getCrime() {
		return crime;
	}
	public void setCrime(String crime) {
		this.crime = crime;
	}
	public String getIdentificador() {
		return identificador;
	}
	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}
	public String getDataOcorrencia() {
		return dataOcorrencia;
	}
	public void setDataOcorrencia(String dataOcorrencia) {
		this.dataOcorrencia = dataOcorrencia;
	}
	public String getPeriodoOcorrencia() {
		return periodoOcorrencia;
	}
	public void setPeriodoOcorrencia(String periodoOcorrencia) {
		this.periodoOcorrencia = periodoOcorrencia;
	}
	public Endereco getLocalOcorrencia() {
		return localOcorrencia;
	}
	public void setLocalOcorrencia(Endereco localOcorrencia) {
		this.localOcorrencia = localOcorrencia;
	}
	public VeiculoVisualizacaoDTO getVeiculoFurtado() {
		return veiculoFurtado;
	}
	public void setVeiculoFurtado(VeiculoVisualizacaoDTO veiculoFurtado) {
		this.veiculoFurtado = veiculoFurtado;
	}
	
}
