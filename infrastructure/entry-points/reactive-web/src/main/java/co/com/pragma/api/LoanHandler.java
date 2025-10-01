package co.com.pragma.api;

import co.com.pragma.api.dto.Report;
import co.com.pragma.api.util.ResponseCode;
import co.com.pragma.mapper.dto.Response;
import co.com.pragma.mapper.mappers.ResponseMapper;
import co.com.pragma.model.loan.constants.LoanStates;
import co.com.pragma.usecase.loan.LoanUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class LoanHandler {
    private final LoanUseCase loanUseCase;

    public Mono<ServerResponse> listenGETUseCase(ServerRequest serverRequest) {

        return Mono.zip(
                        loanUseCase.countByState(LoanStates.APPROVED.getState()),
                        loanUseCase.totalLoansAmount(LoanStates.APPROVED.getState())
                ).map(tuple -> {
                    long count = tuple.getT1();
                    double totalLoansAmount = tuple.getT2();
                    return new Report(count, totalLoansAmount);
                })
                .doOnNext(report -> log.info("report created count:{} totalLoans:{}",report.count(),report.totalAmount()))
                .map(report -> ResponseMapper.mapBodyResponse(ResponseCode.REPORT_CREATED, report))
                .flatMap(response -> ServerResponse.ok().bodyValue(response));
    }

}
