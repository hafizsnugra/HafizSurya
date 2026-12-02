/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kursusmobil;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pengguna")
public class Pengguna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id; // Sesuaikan jika nama kolom primary key di tabel pengguna berbeda

    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;
    
    // admin / peserta (kolom "role" di tabel pengguna)
    @Column(name = "role")
    private String role;

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getRole() { return role == null || role.isBlank() ? "peserta" : role.trim().toLowerCase(); }
    public void setRole(String role) { this.role = role; }

    public boolean isAdmin() { return "admin".equals(getRole()); }
}



