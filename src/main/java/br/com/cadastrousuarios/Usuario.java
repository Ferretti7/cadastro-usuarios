
package br.com.cadastrousuarios;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class Usuario {

    @NotNull(message = "O nome não pode ser nulo.")
    @Size(min = 3, message = "O nome deve possuir pelo menos 3 caracteres.")
    private String nome;

    @NotNull(message = "A idade não pode ser nula.")
    @Positive(message = "A idade deve ser um número positivo.")
    private Integer idade;

    public Usuario() {
    }

    public Usuario(String nome, Integer idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }
}
