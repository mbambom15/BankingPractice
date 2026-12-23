package za.thutobank;

import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/accounts")
@RequestScoped
public class AccountResource {

    @PersistenceContext
    private EntityManager em;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Account> myAccounts() {
        return em.createQuery(
                        "SELECT a FROM Account a WHERE a.owner = 'Thandi' ORDER BY a.id", Account.class)
                .getResultList();
    }
}