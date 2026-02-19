package tech.workx.controller;

import jakarta.transaction.Transactional;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperties;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import tech.workx.model.UserModel;
import tech.workx.service.UserService;

import java.util.UUID;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserController {
    private final UserService userService;

    @ConfigProperty(name = "quarkus.message")
    private String message;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GET
    @Path("message")
    public String getMessage(){
        return message;
    }

    @GET
    public Response findAll(@QueryParam("page") @DefaultValue("0") Integer page, @QueryParam("pageSize") @DefaultValue("10") Integer pageSize){
        var users = userService.findAll(page, pageSize);

        return Response.ok(users).build();
    }

    @POST
    @Transactional
    public Response createUser(UserModel userModel){
        return Response.ok(userService.createUser(userModel)).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response updateUser(@PathParam("id") UUID userId, UserModel userModel){
        return Response.ok(userService.updateUser(userId, userModel)).build();
    }

    @Path("/{id}")
    @GET
    public Response getById(@PathParam("id")UUID userId){
        return Response.ok(userService.findById(userId)).build();
    }

    @Path("/{id}")
    @DELETE
    @Transactional
    public Response deleteById(@PathParam("id")UUID userId){
        userService.deleteById(userId);
        return Response.noContent().build();
    }


}
