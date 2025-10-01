package co.com.pragma.mapper.dto;

public record Response<T>(
        String message,
        String code,
        T data
) {
}
