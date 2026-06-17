package silt.model;
public class CategoriaFinanceira {
    private int idCategoria; private String nome; private String tipo; private String estado;
    public CategoriaFinanceira() {}
    public int getIdCategoria(){return idCategoria;} public void setIdCategoria(int idCategoria){this.idCategoria=idCategoria;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getTipo(){return tipo;} public void setTipo(String tipo){this.tipo=tipo;}
    public String getEstado(){return estado;} public void setEstado(String estado){this.estado=estado;}
    @Override public String toString(){return nome + " (" + tipo + ")";}
}
