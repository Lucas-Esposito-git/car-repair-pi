package com.mycompany.car.repair.pi.model;
public class ClienteModel {
    private Long id; private String nome; private String cpf; private String telefone; private String email; private String endereco;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getCpf(){return cpf;} public void setCpf(String cpf){this.cpf=cpf;}
    public String getTelefone(){return telefone;} public void setTelefone(String telefone){this.telefone=telefone;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getEndereco(){return endereco;} public void setEndereco(String endereco){this.endereco=endereco;}

    @Override public String toString(){
        return (id == null ? "" : id + " - ") + (nome == null ? "Cliente" : nome) + (cpf == null || cpf.isBlank() ? "" : " | CPF: " + cpf);
    }
}
