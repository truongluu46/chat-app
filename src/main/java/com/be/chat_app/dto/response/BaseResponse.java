package com.be.chat_app.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BaseResponse {

    private int statusCode;

    private String description;

    private Object data;

    private Object error;

    private Map<String, Object> additionalData;

    public BaseResponse(int statusCode, String description) {
        this.statusCode = statusCode;
        this.description = description;
    }

    public BaseResponse(int statusCode) {
        super();
        this.statusCode = statusCode;
    }

    public BaseResponse(int statusCode, String description, Object data) {
        this.statusCode = statusCode;
        this.description = description;
        this.data = data;
    }

    public BaseResponse(int statusCode, String description, Object data, Map<String, Object> additionalData) {
        this.statusCode = statusCode;
        this.description = description;
        this.data = data;
        this.additionalData = additionalData;
    }


}
