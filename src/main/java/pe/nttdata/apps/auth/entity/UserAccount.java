package pe.nttdata.apps.auth.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_user_account")
public class UserAccount extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @Column(name = "document_number", nullable = false, unique = true)
    public String documentNumber;

    @Column(name = "full_name", nullable = false)
    public String fullName;

    @Column(name = "email", nullable = false, unique = true)
    public String email;

    @Column(name = "password_hash", nullable = false)
    public String passwordHash;

    @Column(name = "enabled", nullable = false)
    public boolean enabled = true;

    @Column(name = "enabled_for_appointment", nullable = false)
    public boolean enabledForAppointment = true;

    @Column(name = "created_at")
    public LocalDateTime createdAt;

    @Column(name = "updated_at")
    public LocalDateTime updatedAt;

    @PrePersist
    void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}