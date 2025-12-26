package com.itheima.pojo;

//登录信息
public class LoginInfo {
    private Integer id;
    private String username;
    private String name;
    private String token;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public LoginInfo(String token, String name, String username, Integer id) {
        this.token = token;
        this.name = name;
        this.username = username;
        this.id = id;
    }
    public LoginInfo() {
    }
}
