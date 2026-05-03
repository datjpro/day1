package com.you.day1.dto.parent;

import lombok.Data;

@Data
public class ParentResponse {

    private Long id;

    private String fullName;

    private String email;

    private String phone;

    private String address;
}
