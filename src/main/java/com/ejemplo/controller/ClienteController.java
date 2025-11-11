package com.ejemplo.controller;

import com.ejemplo.entity.Cliente;
import com.ejemplo.service.ClienteService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteController {
    @Inject
    ClienteService clienteService;

    @GET
    public List<Cliente> getAll() {
        return clienteService.getAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        Cliente c = clienteService.getById(id);
        if (c == null) return Response.status(404).build();
        return Response.ok(c).build();
    }

    @POST
    public Cliente create(Cliente cliente) {
        return clienteService.create(cliente);
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Cliente cliente) {
        Cliente updated = clienteService.update(id, cliente);
        if (updated == null) return Response.status(404).build();
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = clienteService.delete(id);
        if (!deleted) return Response.status(404).build();
        return Response.noContent().build();
    }
}
