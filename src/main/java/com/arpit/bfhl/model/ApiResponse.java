package com.arpit.bfhl.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse {

    @JsonProperty("is_success")
    private boolean isSuccess;

    @JsonProperty("official_email")
    private String officialEmail;

    private Object data;

    public ApiResponse(boolean isSuccess, String officialEmail) {
        this.isSuccess = isSuccess;
        this.officialEmail = officialEmail;
    }

    public ApiResponse(boolean isSuccess, String officialEmail, Object data) {
        this.isSuccess = isSuccess;
        this.officialEmail = officialEmail;
        this.data = data;
    }

    @JsonProperty("is_success")
    public boolean getIsSuccess() {
        return isSuccess;
    }

    public String getOfficialEmail() {
        return officialEmail;
    }

    public Object getData() {
        return data;
    }
}
