package com.example.smarthealthcare.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class WhoAmIController {
    @GetMapping("/me")
    public Map<String,Object> me(Authentication auth){
        Map<String,Object> m=new LinkedHashMap<>();
        m.put("authenticated", auth!=null && auth.isAuthenticated());
        if(auth!=null){
            m.put("user", auth.getName());
            m.put("authorities", auth.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority).toList());
        }
        return m;
    }
}
