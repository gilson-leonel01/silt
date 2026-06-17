package silt.model;
public class Usuario {
    private int idUsuario; private String nome; private String username; private String senha; private String perfil; private String estado;
    public Usuario() {}
    public Usuario(int idUsuario, String nome, String username, String senha, String perfil, String estado) { this.idUsuario=idUsuario; this.nome=nome; this.username=username; this.senha=senha; this.perfil=perfil; this.estado=estado; }
    public int getIdUsuario(){return idUsuario;} public void setIdUsuario(int idUsuario){this.idUsuario=idUsuario;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getUsername(){return username;} public void setUsername(String username){this.username=username;}
    public String getSenha(){return senha;} public void setSenha(String senha){this.senha=senha;}
    public String getPerfil(){return perfil;} public void setPerfil(String perfil){this.perfil=perfil;}
    public String getEstado(){return estado;} public void setEstado(String estado){this.estado=estado;}
}
