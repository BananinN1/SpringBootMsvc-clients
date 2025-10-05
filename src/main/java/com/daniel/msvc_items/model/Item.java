package com.daniel.msvc_items.model;

import org.springframework.boot.autoconfigure.security.SecurityProperties.User;

public record Item(Users users, int contrasenia) {


}
