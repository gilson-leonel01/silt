package silt.model;
public class ClienteDepartamento {
    private int idClienteDepartamento; private String nome; private String tipo; private String telefone; private String email; private String endereco; private String estado;
    public ClienteDepartamento() {}
    public int getIdClienteDepartamento(){return idClienteDepartamento;} public void setIdClienteDepartamento(int idClienteDepartamento){this.idClienteDepartamento=idClienteDepartamento;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getTipo(){return tipo;} public void setTipo(String tipo){this.tipo=tipo;}
    public String getTelefone(){return telefone;} public void setTelefone(String telefone){this.telefone=telefone;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getEndereco(){return endereco;} public void setEndereco(String endereco){this.endereco=endereco;}
    public String getEstado(){return estado;} public void setEstado(String estado){this.estado=estado;}
    @Override public String toString(){return nome + " (" + tipo + ")";}
}
