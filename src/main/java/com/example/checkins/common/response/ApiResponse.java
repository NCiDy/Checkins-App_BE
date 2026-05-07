package main.java.com.example.Checkins.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Generic API response wrapper.
 * <p>
 * This class provides a standard response structure
 * for all REST APIs in the system.
 *
 * <pre>
 * {
 *   "code": "200",
 *   "message": "Success",
 *   "data": {},
 *   "errors": {},
 *   "timestamp": "2025-12-22T22:30:00"
 * }
 * </pre>
 *
 * @param <T> the type of response data
 *
 * @author Hoang
 * @since 1.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Application-specific response code.
     * Example: 200, USER_404, VALIDATION_400
     */
    private String code;

    /**
     * Human-readable message for client.
     */
    private String message;

    /**
     * Actual response data.
     */
    private T data;

    /**
     * Error details (used for validation or business errors).
     */
    private Object errors;

    /**
     * Response creation timestamp.
     */
    private LocalDateTime timestamp;

    /**
     * Factory method for successful response.
     *
     * @param code    response code
     * @param message response message
     * @param data    response data
     * @param <T>     type of data
     * @return ApiResponse instance
     */
    public static <T> ApiResponse<T> success(String code, String message, T data) {
        return ApiResponse.<T>builder()
                .code(code)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Factory method for error response.
     *
     * @param code    response code
     * @param message response message
     * @param errors  error details
     * @return ApiResponse instance
     */
    public static ApiResponse<Object> error(String code, String message, Object errors) {
        return ApiResponse.builder()
                .code(code)
                .message(message)
                .errors(errors)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
