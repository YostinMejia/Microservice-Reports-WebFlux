package co.com.pragma.errors.dto;

import java.util.List;

public record MultipleErrorsResponse(List<String> errors, String message, String code) {
}
