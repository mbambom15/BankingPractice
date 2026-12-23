package za.thutobank;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class BankException extends RuntimeException {

    private final int status;

    public BankException(int status, String message) {
        super(message);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}