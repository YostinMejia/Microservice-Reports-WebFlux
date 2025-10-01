package co.com.pragma.mapper.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CreateLoan(
        @NotNull
        @NotBlank
        UUID idApplication,
        @NotNull
        @NotBlank
        String state,
        @NotNull
        @Positive
        Double loanAmount
) {
}
