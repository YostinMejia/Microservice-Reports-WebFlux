package co.com.pragma.model.loan.gateways;

import co.com.pragma.model.loan.Loan;
import reactor.core.publisher.Mono;

public interface LoanRepository {
    Mono<Long> countByState(String state);
    Mono<Double> totalLoansAmount(String state);
    Mono<Loan> save(Loan loan);
}
