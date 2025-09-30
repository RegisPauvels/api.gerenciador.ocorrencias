package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.endpoints;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.VeiculoVisualizacaoDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.servico.VeiculoService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/veiculo")
public class VeiculoEndpoint {
	
	@Autowired
	private VeiculoService veiculoService;
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response listarBoletins() {

		List<VeiculoVisualizacaoDTO> veiculos = veiculoService.listarVeiculos();

		return Response.ok(veiculos).build();
	}
	
	@GET
    @Path("/placa={placa}")
    public Response listarPorPlaca(@PathParam("placa") String placa) {
        List<VeiculoVisualizacaoDTO> veiculos = veiculoService.listarPorPlaca(placa);
        return Response.ok(veiculos).build();
    }

    
    @GET
    @Path("/cor={cor}")
    public Response listarPorCor(@PathParam("cor") String cor) {
        List<VeiculoVisualizacaoDTO> veiculos = veiculoService.listarPorCor(cor);
        return Response.ok(veiculos).build();
    }


    @GET
    @Path("/tipo={tipo}")
    public Response listarPorTipo(@PathParam("tipo") String tipo) {
        List<VeiculoVisualizacaoDTO> veiculos = veiculoService.listarPorTipo(tipo);
        return Response.ok(veiculos).build();
    }
}
