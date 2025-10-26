package com.app.dto.request;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class UserDto {
    private String userId;
    private String email;
    private String username;
}
