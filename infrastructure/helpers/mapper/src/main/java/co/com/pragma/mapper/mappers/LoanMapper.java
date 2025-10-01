package co.com.pragma.mapper.mappers;

import co.com.pragma.errors.exceptions.BusinessException;
import co.com.pragma.mapper.dto.CreateLoan;
import co.com.pragma.mapper.exceptions.ValidationErrorMessages;
import co.com.pragma.model.loan.Loan;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class LoanMapper {
    private final ObjectMapper objectMapper = new ObjectMapper();

    public Mono<Loan> createLoanParseBody(String body) {
        return Mono.fromCallable(() -> objectMapper.readValue(body, CreateLoan.class))
                .map(dto-> Loan.builder()
                        .id(dto.idApplication())
                        .state(dto.state())
                        .amount(dto.loanAmount())
                        .build())
                .onErrorMap(e -> new BusinessException(ValidationErrorMessages.CREATE_LOAN_JSON_PARSE_FAILED));
    }
}
