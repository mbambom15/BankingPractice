package za.thutobank;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/transfers")
@RequestScoped
public class TransferResource {

    @Inject
    private TransferService transfers;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response send(TransferRequest request) {
        if (request.fromAccountId() == null || request.toAccountNumber() == null) {
            throw new BankException(400, "Choose an account to pay from and an account to pay.");
        }
        if (request.amount() == null || request.amount().signum() <= 0 || request.amount().scale() > 2) {
            throw new BankException(400, "Enter an amount in rands and cents, for example 250.00.");
        }
        transfers.transfer(request.fromAccountId(), request.toAccountNumber(), request.amount());
        return Response.noContent().build();
    }
}