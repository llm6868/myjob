package com.example.pojo;

import cn.hutool.system.UserInfo;
import lombok.Data;

@Data
public class LoginResponse {
    private String token;

    private Account account;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

}
