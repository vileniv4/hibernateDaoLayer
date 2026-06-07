package ru.netology.hibernatedaolayer.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.security.RolesAllowed;

@RestController
@RequestMapping("/secure-methods")
public class MethodSecurityController {

    /**
     * Доступ только для пользователей с ролью READ.
     */
    @GetMapping("/read")
    @Secured("ROLE_READ")
    public String readData() {
        return "Данные доступны только для роли READ!";
    }

    /**
     * Доступ только для пользователей с ролью WRITE.
     */
    @GetMapping("/write")
    @RolesAllowed("WRITE")
    public String writeData() {
        return "Данные доступны только для роли WRITE!";
    }

    /**
     * Доступ для пользователей с ролью WRITE или DELETE.
     */
    @GetMapping("/write-or-delete")
    @PreAuthorize("hasAnyRole('WRITE', 'DELETE')")
    public String writeOrDeleteData() {
        return "Данные доступны для ролей WRITE или DELETE!";
    }

    /**
     * Доступ только если query-параметр username совпадает
     * с именем текущего аутентифицированного пользователя.
     */
    @GetMapping("/personal")
    @PreAuthorize("#username == authentication.name")
    public String personalData(@RequestParam String username) {
        return "Персональные данные для пользователя: " + username;
    }
}