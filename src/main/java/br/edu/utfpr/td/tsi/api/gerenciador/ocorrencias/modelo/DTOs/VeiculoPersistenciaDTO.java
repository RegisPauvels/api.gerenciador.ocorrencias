package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.Emplacamento;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.Veiculo;

@Document(collection = "veiculos")
public class VeiculoPersistenciaDTO {
    @Id
    private String id;

    private int anoFabricacao;
    private String cor;
    private String marca;
    private String tipoVeiculo;
    private Emplacamento emplacamento;

    private String  boletimId;
    
    public VeiculoPersistenciaDTO(Veiculo v) {
    	this.anoFabricacao = v.getAnoFabricacao();
    	this.cor = v.getCor();
    	this.marca = v.getMarca();
    	this.tipoVeiculo = v.getTipoVeiculo();
    	this.emplacamento = v.getEmplacamento();
    }
    
	public void atualizarCom(Veiculo v) {
	    this.setAnoFabricacao(v.getAnoFabricacao());
	    this.setCor(v.getCor());
	    this.setMarca(v.getMarca());
	    this.setTipoVeiculo(v.getTipoVeiculo());
	    this.setEmplacamento(v.getEmplacamento());
	}
    
    public VeiculoPersistenciaDTO() {}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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

	public Emplacamento getEmplacamento() {
		return emplacamento;
	}

	public void setEmplacamento(Emplacamento emplacamento) {
		this.emplacamento = emplacamento;
	}

	public String getBoletimId() {
		return boletimId;
	}

	public void setBoletimId(String boletimId) {
		this.boletimId = boletimId;
	}

	

}
