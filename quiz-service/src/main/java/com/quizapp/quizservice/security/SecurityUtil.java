package com.quizapp.quizservice.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {

    public static String getLoggedInUsername() {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        return auth.getName(); // Username stored in authentication
    }
}
