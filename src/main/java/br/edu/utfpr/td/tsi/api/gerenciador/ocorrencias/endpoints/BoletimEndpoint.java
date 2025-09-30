package br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.endpoints;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.BoletimFurtoVeiculo;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.modelo.DTOs.BoletimVisualizacaoDTO;
import br.edu.utfpr.td.tsi.api.gerenciador.ocorrencias.servico.BoletimService;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/boletim")
public class BoletimEndpoint {

	@Autowired
	private BoletimService boletimService;

	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response cadastrarBoletim(@Valid BoletimFurtoVeiculo boletim) {

		boletimService.gravarBoletim(boletim);

		return Response.status(Response.Status.CREATED).build();
	}

	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response listarBoletins() {

		List<BoletimVisualizacaoDTO> boletins = boletimService.listarBoletins();

		return Response.ok(boletins).build();
	}

	@PUT
	@Path("/{id}")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response atualizarBoletim(@PathParam("id") String id, BoletimFurtoVeiculo boletim) {

		boolean atualizado = boletimService.atualizarBoletim(id, boletim);

		if (atualizado) {
			return Response.ok().build();
		} else {
			return Response.status(Response.Status.NOT_FOUND).build();
		}
	}

	@DELETE
	@Path("/{id}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response excluirBoletim(@PathParam("id") String id) {

		boolean excluido = boletimService.excluirBoletim(id);

		if (excluido) {
			return Response.noContent().build();
		} else {
			return Response.status(Response.Status.NOT_FOUND).build();
		}
	}

	@GET
	@Path("/{id}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response listarPorId(@PathParam("id") String id) {
		BoletimVisualizacaoDTO boletim = boletimService.listarPorId(id);

		if (boletim == null) {
			return Response.status(Response.Status.NOT_FOUND).build();
		}
		return Response.ok(boletim).build();
	}


	@GET
	@Path("/cidade={cidade}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response listarPorCidade(@PathParam("cidade") String cidade) {
		List<BoletimVisualizacaoDTO> boletins = boletimService.listarPorCidade(cidade);
		return Response.ok(boletins).build();
	}


	@GET
	@Path("/periodo={periodo}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response listarPorPeriodo(@PathParam("periodo") String periodo) {
		try {
			List<BoletimVisualizacaoDTO> boletins = boletimService.listarPorPeriodo(periodo);
			return Response.ok(boletins).build();
		} catch (IllegalArgumentException e) {
			return Response.status(Response.Status.BAD_REQUEST)
					.entity("Período inválido. Valores aceitos: MANHA, TARDE, NOITE, MADRUGADA").build();
		}
	}

}
