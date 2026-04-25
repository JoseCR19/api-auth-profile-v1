package pe.nttdata.apps.auth.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import pe.nttdata.apps.auth.entity.UserAccount;

import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class UserAccountRepository implements PanacheRepositoryBase<UserAccount, UUID> {

    public Optional<UserAccount> findByDocumentNumber(String documentNumber) {
        return find("documentNumber", documentNumber).firstResultOptional();
    }

    public Optional<UserAccount> findByEmail(String email) {
        return find("email", email).firstResultOptional();
    }

    public boolean existsByDocumentNumber(String documentNumber) {
        return findByDocumentNumber(documentNumber).isPresent();
    }

    public boolean existsByEmail(String email) {
        return findByEmail(email).isPresent();
    }
}