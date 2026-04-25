package pe.nttdata.apps.auth.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotAuthorizedException;
import jakarta.ws.rs.NotFoundException;
import pe.nttdata.apps.auth.dto.AuthResponse;
import pe.nttdata.apps.auth.dto.LoginRequest;
import pe.nttdata.apps.auth.dto.ProfileResponse;
import pe.nttdata.apps.auth.dto.RegisterRequest;
import pe.nttdata.apps.auth.entity.UserAccount;
import pe.nttdata.apps.auth.repository.UserAccountRepository;
import pe.nttdata.apps.auth.security.JwtService;
import pe.nttdata.apps.auth.security.PasswordService;

@ApplicationScoped
public class AuthService {

    @Inject
    UserAccountRepository userAccountRepository;

    @Inject
    PasswordService passwordService;

    @Inject
    JwtService jwtService;

    @Transactional
    public ProfileResponse register(RegisterRequest request) {
        validateRegisterRequest(request);

        if (userAccountRepository.existsByDocumentNumber(request.documentNumber)) {
            throw new BadRequestException("Document number already registered");
        }

        if (userAccountRepository.existsByEmail(request.email)) {
            throw new BadRequestException("Email already registered");
        }

        UserAccount userAccount = new UserAccount();
        userAccount.documentNumber = request.documentNumber;
        userAccount.fullName = request.fullName;
        userAccount.email = request.email;
        userAccount.passwordHash = passwordService.hash(request.password);
        userAccount.enabled = true;
        userAccount.enabledForAppointment = true;

        userAccountRepository.persist(userAccount);

        return toProfileResponse(userAccount);
    }

    public AuthResponse login(LoginRequest request) {
        if (request == null || isBlank(request.documentNumber) || isBlank(request.password)) {
            throw new BadRequestException("Document number and password are required");
        }

        UserAccount userAccount = userAccountRepository.findByDocumentNumber(request.documentNumber)
                .orElseThrow(() -> new NotAuthorizedException("Invalid credentials"));

        if (!userAccount.enabled) {
            throw new NotAuthorizedException("User account is disabled");
        }

        if (!passwordService.matches(request.password, userAccount.passwordHash)) {
            throw new NotAuthorizedException("Invalid credentials");
        }

        String token = jwtService.generateToken(userAccount);

        return new AuthResponse(token, "Bearer", jwtService.expiresIn());
    }

    public ProfileResponse getProfile(String documentNumber) {
        UserAccount userAccount = userAccountRepository.findByDocumentNumber(documentNumber)
                .orElseThrow(() -> new NotFoundException("User account not found"));

        return toProfileResponse(userAccount);
    }

    private void validateRegisterRequest(RegisterRequest request) {
        if (request == null) {
            throw new BadRequestException("Request body is required");
        }

        if (isBlank(request.documentNumber)) {
            throw new BadRequestException("Document number is required");
        }

        if (isBlank(request.fullName)) {
            throw new BadRequestException("Full name is required");
        }

        if (isBlank(request.email)) {
            throw new BadRequestException("Email is required");
        }

        if (isBlank(request.password)) {
            throw new BadRequestException("Password is required");
        }

        if (request.password.length() < 6) {
            throw new BadRequestException("Password must have at least 6 characters");
        }
    }

    private ProfileResponse toProfileResponse(UserAccount userAccount) {
        return new ProfileResponse(
                userAccount.documentNumber,
                userAccount.fullName,
                userAccount.email,
                userAccount.enabled,
                userAccount.enabledForAppointment
        );
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}