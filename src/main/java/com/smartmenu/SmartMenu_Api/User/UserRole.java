package com.smartmenu.SmartMenu_Api.User;

import lombok.Getter;

@Getter
public enum UserRole {
    ADMIN("admin"),
    KITCHEN("kitchen"),
    WAITER("waiter");

    private  String role;

    UserRole(String role){
        this.role = role;
    }
}
