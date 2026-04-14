package com.microservices.user.controllers;

import com.microservices.user.dtos.UserRecordDto;
import com.microservices.user.models.User;
import com.microservices.user.services.UserService;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/user")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @POST
    public Response saveUser(@Valid UserRecordDto userDto) {
        var user = new User();
        user.setName(userDto.name());
        user.setEmail(userDto.email());
        User savedUser = userService.save(user);
        return Response.status(Response.Status.CREATED).entity(savedUser).build();
    }
}
