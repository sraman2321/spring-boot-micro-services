package com.rs.users.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"success", "status", "data", "error"})
public class APIResponse<T> {

    private final boolean success;
    private final Status status;
    private final T data;
    private final ErrorResponse error;

    private APIResponse(boolean success, Status status, T data, ErrorResponse error) {
        this.success = success;
        this.status = status;
        this.data = data;
        this.error = error;
    }

    public static <T> APIResponse<T> success(T data) {
        return new APIResponse<>(true, Status.SUCCESS, data, null);
    }

    public static APIResponse<ErrorResponse> error(ErrorResponse error) {
        return new APIResponse<>(false, Status.FAILED, null, error);
    }
}

