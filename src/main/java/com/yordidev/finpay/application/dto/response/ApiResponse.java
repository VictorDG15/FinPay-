package com.yordidev.finpay.application.dto.response;


import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Standardized API response wrapper")
public class ApiResponse<T> {

    @Schema(description = "Indicates whether the request succeeded", example = "true")
    private final boolean success;

    @Schema(description = "Human-readable status message", example = "Payment created successfully")
    private final String message;

    @Schema(description = "Response payload (null on errors)")
    private final T data;

    @Schema(description = "Error code (null on success)", example = "PAYMENT_NOT_FOUND")
    private final String errorCode;

    @Schema(description = "Timestamp of the response")
    private final LocalDateTime timestamp;

    /** Convenience factory for successful responses with data. */
    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /** Convenience factory for error responses. */
    public static <T> ApiResponse<T> error(String errorCode, String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .errorCode(errorCode)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
