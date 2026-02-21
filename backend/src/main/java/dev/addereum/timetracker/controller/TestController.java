package dev.addereum.timetracker.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * Test controller to demonstrate role-based access control.
 */
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/test")
public class TestController {

    /**
     * Public endpoint - accessible by everyone.
     */
    @GetMapping("/public")
    public String publicAccess() {
        return "Public Content.";
    }

    /**
     * MITARBEITER endpoint - accessible only by users with MITARBEITER role.
     */
    @GetMapping("/mitarbeiter")
    @PreAuthorize("hasRole('MITARBEITER')")
    public String mitarbeiterAccess() {
        return "Mitarbeiter Content.";
    }

    /**
     * CHEF endpoint - accessible only by users with CHEF role.
     */
    @GetMapping("/chef")
    @PreAuthorize("hasRole('CHEF')")
    public String chefAccess() {
        return "Chef Content.";
    }

    /**
     * ADMIN endpoint - accessible only by users with ADMIN role.
     */
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminAccess() {
        return "Admin Content.";
    }

    /**
     * Combined endpoint - accessible by CHEF and ADMIN.
     */
    @GetMapping("/management")
    @PreAuthorize("hasRole('CHEF') or hasRole('ADMIN')")
    public String managementAccess() {
        return "Management Content (Chef or Admin).";
    }

    /**
     * All roles endpoint - accessible by any authenticated user.
     */
    @GetMapping("/authenticated")
    @PreAuthorize("isAuthenticated()")
    public String authenticatedAccess() {
        return "Any authenticated user can see this.";
    }
}