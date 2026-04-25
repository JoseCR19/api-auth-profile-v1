package pe.nttdata.apps.auth.dto;

public class ProfileResponse {

    public String documentNumber;
    public String fullName;
    public String email;
    public boolean enabled;
    public boolean enabledForAppointment;

    public ProfileResponse(String documentNumber, String fullName, String email,
                           boolean enabled, boolean enabledForAppointment) {
        this.documentNumber = documentNumber;
        this.fullName = fullName;
        this.email = email;
        this.enabled = enabled;
        this.enabledForAppointment = enabledForAppointment;
    }
}