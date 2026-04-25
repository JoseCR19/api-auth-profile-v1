package pe.nttdata.apps.auth.resource;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.jwt.JsonWebToken;
import pe.nttdata.apps.auth.dto.AuthResponse;
import pe.nttdata.apps.auth.dto.LoginRequest;
import pe.nttdata.apps.auth.dto.ProfileResponse;
import pe.nttdata.apps.auth.dto.RegisterRequest;
import pe.nttdata.apps.auth.service.AuthService;

@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    AuthService authService;

    @Inject
    JsonWebToken jwt;

    @POST
    @Path("/register")
    public ProfileResponse register(RegisterRequest request) {
        return authService.register(request);
    }

    @POST
    @Path("/login")
    public AuthResponse login(LoginRequest request) {
        return authService.login(request);
    }

    @GET
    @Path("/profile")
    @RolesAllowed("PATIENT")
    public ProfileResponse profile() {
        String documentNumber = jwt.getSubject();
        return authService.getProfile(documentNumber);
    }
}