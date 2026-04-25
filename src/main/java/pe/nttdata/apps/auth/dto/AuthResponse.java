package pe.nttdata.apps.auth.dto;

public class AuthResponse {

    public String accessToken;
    public String tokenType;
    public Long expiresIn;

    public AuthResponse(String accessToken, String tokenType, Long expiresIn) {
        this.accessToken = accessToken;
        this.tokenType = tokenType;
        this.expiresIn = expiresIn;
    }
}