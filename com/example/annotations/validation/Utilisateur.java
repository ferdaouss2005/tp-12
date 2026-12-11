
package com.example.annotations.validation;

public class Utilisateur {

    @NotNull(message = "Le nom est obligatoire")
    @Length(min = 3, max = 20,
            message = "Longueur invalide pour le nom")
    private String nom;

    @NotNull(message = "L'email est obligatoire")
    private String email;

    @NotNull(message = "Le mot de passe est obligatoire")
    @Length(min = 8, max = 30,
            message = "Longueur invalide pour le mot de passe")
    private String password;

    public Utilisateur(String nom, String email, String password) {

        this.nom = nom;
        this.email = email;
        this.password = password;
    }
}
