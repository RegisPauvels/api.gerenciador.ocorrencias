package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.BoletimFurtoVeiculo;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.Endereco;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

@Document(collection = "boletins")
public class BoletimPersistenciaDTO {
    @Id
    private String id;
    
    @NotNull(message = "A data da ocorrência é obrigatória")
    @PastOrPresent(message = "A data da ocorrência não pode ser no futuro")
    private LocalDate dataOcorrencia;
    
    @NotNull(message = "O período da ocorrência é obrigatório")
    private String periodoOcorrencia;
    
    @NotNull(message = "A parte envolvida é obrigatória")
    private String parteId;
    
    @NotNull(message = "O endereço é obrigatório")
    private Endereco localOcorrencia;
    
    @NotNull(message = "O veículo furtado é obrigatório")
    private String veiculoFurtadoId;
    
    public BoletimPersistenciaDTO(BoletimFurtoVeiculo b) {
    	this.dataOcorrencia = b.getDataOcorrencia();
    	this.periodoOcorrencia = b.getPeriodoOcorrencia();
    	this.localOcorrencia = b.getLocalOcorrencia();
    }
    
    public BoletimPersistenciaDTO() {
	}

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

	public String getParteId() {
		return parteId;
	}

	public void setParteId(String parteId) {
		this.parteId = parteId;
	}

	public Endereco getLocalOcorrencia() {
		return localOcorrencia;
	}

	public void setLocalOcorrencia(Endereco localOcorrencia) {
		this.localOcorrencia = localOcorrencia;
	}

	public String getVeiculoFurtadoId() {
		return veiculoFurtadoId;
	}

	public void setVeiculoFurtadoId(String veiculoFurtadoId) {
		this.veiculoFurtadoId = veiculoFurtadoId;
	}
	
	
    
}
