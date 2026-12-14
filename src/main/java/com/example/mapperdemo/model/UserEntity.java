package com.example.mapperdemo.model;

import jakarta.persistence.*;

    import jakarta.persistence.*;
import org.hibernate.dialect.function.ListaggStringAggEmulation;

@Entity
    @Table(name ="users")
    public class UserEntity{

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)

        private int id;
        private String fullName;
        private String email;
        private String secretPassword;

        public UserEntity(){}

        public UserEntity(String fullName, String email, String secretPassword){
            this.fullName = fullName;
            this.email = email;
            this.secretPassword = secretPassword;

        }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSecretPassword() {
        return secretPassword;
    }

    public void setSecretPassword(String secretPassword) {
        this.secretPassword = secretPassword;
    }
}
