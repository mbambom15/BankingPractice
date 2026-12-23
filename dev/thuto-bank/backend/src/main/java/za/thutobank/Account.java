package za.thutobank;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity
public class Account {

    @Id
    private Long id;

    private String owner;

    @Column(name = "account_number")
    private String accountNumber;

    private String name;

    @Column(precision = 19, scale = 2)
    private BigDecimal balance;

    public Long getId() { return id; }
    public String getOwner() { return owner; }
    public String getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
    public BigDecimal getBalance() { return balance; }

    public void setBalance(BigDecimal balance) { this.balance = balance; }
}