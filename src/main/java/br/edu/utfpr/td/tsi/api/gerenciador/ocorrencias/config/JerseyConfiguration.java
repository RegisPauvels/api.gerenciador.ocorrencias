package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.stereotype.Component;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.endpoints.BoletimEndpoint;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.endpoints.VeiculoEndpoint;
import jakarta.ws.rs.ApplicationPath;
@Component
@ApplicationPath("/delegacia")
public class JerseyConfiguration extends ResourceConfig{
	
	public JerseyConfiguration() {
		register(BoletimEndpoint.class);
		register(VeiculoEndpoint.class);
		register(CorsFilter.class);
	}
}
