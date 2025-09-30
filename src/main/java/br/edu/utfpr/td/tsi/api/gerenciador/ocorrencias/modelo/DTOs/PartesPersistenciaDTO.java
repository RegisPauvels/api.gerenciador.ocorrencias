package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs;

import org.springframework.data.annotation.Id;

import org.springframework.data.mongodb.core.mapping.Document;


import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.Parte;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Document(collection = "partes")
public class PartesPersistenciaDTO {
	@Id
    private String id;
	
	@NotBlank(message = "O nome é obrigatório")
    private String nome;
	
    @Email(message = "E-mail inválido")
    @NotBlank(message = "O e-mail é obrigatório")
    private String email;
    
    @NotBlank(message = "O telefone é obrigatório")
    private String telefone;
    
    @NotBlank(message = "O tipo de envolvimento é obrigatório")
    private String tipoEnvolvimento;
    
    @NotBlank(message = "O boletimId é obrigatório")
    private String boletimId;
    
    public PartesPersistenciaDTO(Parte p) {
    	this.nome = p.getNome();
    	this.email = p.getEmail();
    	this.telefone = p.getTelefone();
    	this.tipoEnvolvimento = p.getTipoEnvolvimento();
    }
    
	public void atualizarCom(Parte p) {
	    this.setNome(p.getNome());
	    this.setEmail(p.getEmail());
	    this.setTelefone(p.getTelefone());
	    this.setTipoEnvolvimento(tipoEnvolvimento);
	}
    
    public PartesPersistenciaDTO() {}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getTipoEnvolvimento() {
		return tipoEnvolvimento;
	}

	public void setTipoEnvolvimento(String tipoEnvolvimento) {
		this.tipoEnvolvimento = tipoEnvolvimento;
	}

	public String getBoletimId() {
		return boletimId;
	}

	public void setBoletimId(String boletimId) {
		this.boletimId = boletimId;
	}
	
	
    
}
