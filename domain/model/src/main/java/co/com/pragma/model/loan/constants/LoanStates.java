package co.com.pragma.model.loan.constants;

import lombok.Getter;

@Getter
public enum LoanStates {
    APPROVED("aprobado");

    private final String state;

    LoanStates(String state) {
        this.state = state;
    }
}
