package com.example.habilitations;

import com.example.habilitations.dto.CreateUserRequest;
import com.example.habilitations.entity.UserEntity;
import com.example.habilitations.service.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    private UserService userService;

    @GET
    public List<UserEntity> getAllUsers() {
        return userService.getAllUsers();
    }

    @POST
    public Response createUser(CreateUserRequest request) {
        UserEntity created = userService.createUser(request);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT
    @Path("/{id}/disable")
    public UserEntity disableUser(@PathParam("id") Long id) {
        return userService.disableUser(id);
    }
}