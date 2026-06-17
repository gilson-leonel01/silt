package silt.model;
import java.math.BigDecimal;
public class Produto {
    private int idProduto; private String codigo; private String nome; private String categoria; private String unidadeMedida; private BigDecimal quantidadeStock; private BigDecimal stockMinimo; private BigDecimal precoUnitario; private String estado;
    public Produto() {}
    public int getIdProduto(){return idProduto;} public void setIdProduto(int idProduto){this.idProduto=idProduto;}
    public String getCodigo(){return codigo;} public void setCodigo(String codigo){this.codigo=codigo;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getCategoria(){return categoria;} public void setCategoria(String categoria){this.categoria=categoria;}
    public String getUnidadeMedida(){return unidadeMedida;} public void setUnidadeMedida(String unidadeMedida){this.unidadeMedida=unidadeMedida;}
    public BigDecimal getQuantidadeStock(){return quantidadeStock;} public void setQuantidadeStock(BigDecimal quantidadeStock){this.quantidadeStock=quantidadeStock;}
    public BigDecimal getStockMinimo(){return stockMinimo;} public void setStockMinimo(BigDecimal stockMinimo){this.stockMinimo=stockMinimo;}
    public BigDecimal getPrecoUnitario(){return precoUnitario;} public void setPrecoUnitario(BigDecimal precoUnitario){this.precoUnitario=precoUnitario;}
    public String getEstado(){return estado;} public void setEstado(String estado){this.estado=estado;}
    public boolean isStockBaixo(){ return quantidadeStock != null && stockMinimo != null && quantidadeStock.compareTo(stockMinimo) <= 0; }
    @Override public String toString(){ return codigo + " - " + nome + " | Stock: " + quantidadeStock; }
}
