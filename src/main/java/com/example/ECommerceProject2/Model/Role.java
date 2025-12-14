package com.example.ECommerceProject2.Model;

    import jakarta.persistence.*;

    @Entity
    @Table(name = "roles")
    public class Role {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Enumerated(EnumType.STRING)
        @Column(length = 20)
        private RoleName name; // Use an enum for predefined roles

        // Enum for clarity and type safety
        public enum RoleName {
            ROLE_USER,
            ROLE_ADMIN
        }

        // Constructor, Getters, and Setters
        public Role() {}
        public RoleName getName() { return name; }
        public void setName(RoleName name) { this.name = name; }
        // ... other getters/setters
    }

