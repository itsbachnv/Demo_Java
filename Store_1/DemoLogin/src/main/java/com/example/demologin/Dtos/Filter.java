package com.example.demologin.Dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Filter {
    private String username;
    private String email;
    private String status;

    public Filter(String username, String email, String status) {
        this.username = username;
        this.email = email;
        this.status = status;
    }
}
