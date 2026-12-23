package za.thutobank;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.math.BigDecimal;

@Stateless
public class TransferService {

    @PersistenceContext
    private EntityManager em;

    public void transfer(Long fromId, String toNumber, BigDecimal amount) {
        Account from = em.find(Account.class, fromId);
        Account to = findByNumber(toNumber);

        if (from == null || !from.getOwner().equals("Thandi")) {
            throw new BankException(404, "Account not found.");
        }
        if (from.getId().equals(to.getId())) {
            throw new BankException(400, "Choose two different accounts.");
        }
        if (from.getBalance().compareTo(amount) < 0) {
            throw new BankException(422, "Not enough money in " + from.getName() + ".");
        }

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));
    }

    private Account findByNumber(String number) {
        return em.createQuery("SELECT a FROM Account a WHERE a.accountNumber = :number", Account.class)
                .setParameter("number", number)
                .getResultStream()
                .findFirst()
                .orElseThrow(() -> new BankException(404, "No account has that number."));
    }
}