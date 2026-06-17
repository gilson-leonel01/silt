package silt.model;
public class Fornecedor {
    private int idFornecedor; private String nome; private String nif; private String telefone; private String email; private String endereco; private String estado;
    public Fornecedor() {}
    public int getIdFornecedor(){return idFornecedor;} public void setIdFornecedor(int idFornecedor){this.idFornecedor=idFornecedor;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getNif(){return nif;} public void setNif(String nif){this.nif=nif;}
    public String getTelefone(){return telefone;} public void setTelefone(String telefone){this.telefone=telefone;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getEndereco(){return endereco;} public void setEndereco(String endereco){this.endereco=endereco;}
    public String getEstado(){return estado;} public void setEstado(String estado){this.estado=estado;}
    @Override public String toString(){return nome;}
}
