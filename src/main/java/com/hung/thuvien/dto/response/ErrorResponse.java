package com.hung.thuvien.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Setter
@Builder
@JsonInclude  // trường nào null thì không đưa vào json
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    private Map<String, String> fieldErrors;      // chỉ có khi lỗi validation: tên trường và lý do
}
