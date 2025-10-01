package co.com.pragma.usecase.loan;

import co.com.pragma.model.loan.Loan;
import co.com.pragma.model.loan.gateways.LoanRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class LoanUseCase {

    private final LoanRepository loanRepository;

    public Mono<Loan> save(Loan loan){
        return loanRepository.save(loan);
    }

    public Mono<Long> countByState(String state){
        return loanRepository.countByState(state);
    }

    public Mono<Double> totalLoansAmount(String state){
        return loanRepository.totalLoansAmount(state);
    }
}
