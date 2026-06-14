package com.turkcell.user_service.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Resource server'ı uçtan uca test edebilmek için product-service'tekine benzer
// korunan bir uç. Gateway zaten /api/users/** -> user-service yönlendiriyor.
@RestController
@RequestMapping("/api/users")
public class UsersController {

    @GetMapping()
    public String hello(@AuthenticationPrincipal Jwt jwt) {
        return "Hello from user-service, " + jwt.getClaimAsString("preferred_username");
    }

}
