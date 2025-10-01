package co.com.pragma.sqs.listener;

import co.com.pragma.mapper.mappers.LoanMapper;
import co.com.pragma.usecase.loan.LoanUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.sqs.model.Message;

import java.util.function.Function;

@Slf4j
@Service
@RequiredArgsConstructor
public class SQSProcessor implements Function<Message, Mono<Void>> {
    private final LoanUseCase loanUseCase;
    private final LoanMapper loanMapper;

    @Override
    public Mono<Void> apply(Message message) {
        return Mono.just(message.body())
                .doOnNext(loan -> log.info("Sqs state received {}", message.body()))
                .flatMap(loanMapper::createLoanParseBody)
                .flatMap(loanUseCase::save)
                .doOnNext(loan -> log.info("Loan saved {}",loan))
                .then();

    }

}
