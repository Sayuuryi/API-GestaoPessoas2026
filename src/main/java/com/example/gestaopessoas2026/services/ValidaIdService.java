package com.example.gestaopessoas2026.services;

import org.springframework.stereotype.Service;

@Service
public class ValidaIdService {

    public boolean validaId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }

        id = id.trim();

        if (!id.matches("\\d+")) {
            return false;
        }

        try {
            return convertToLong(id) >= 1;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public Long convertToLong(String num) {
        return Long.parseLong(num.trim());
    }
}
