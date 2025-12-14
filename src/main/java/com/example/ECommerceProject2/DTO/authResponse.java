package com.example.ECommerceProject2.DTO;

public class authResponse {
        private String token;

        public authResponse(String token) {
            this.token = token;
        }

        // Getter
        public String getToken() { return token; }
        public void setToken(String token) { this.token = token; }
    }

