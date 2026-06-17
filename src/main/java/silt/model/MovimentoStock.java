package silt.model;
import java.math.BigDecimal; import java.time.LocalDateTime;
public class MovimentoStock {
    private int idMovimento; private Produto produto; private Fornecedor fornecedor; private ClienteDepartamento clienteDepartamento; private Usuario usuario; private String tipoMovimento; private BigDecimal quantidade; private BigDecimal valorUnitario; private BigDecimal valorTotal; private LocalDateTime dataMovimento; private String observacao;
    public int getIdMovimento(){return idMovimento;} public void setIdMovimento(int idMovimento){this.idMovimento=idMovimento;}
    public Produto getProduto(){return produto;} public void setProduto(Produto produto){this.produto=produto;}
    public Fornecedor getFornecedor(){return fornecedor;} public void setFornecedor(Fornecedor fornecedor){this.fornecedor=fornecedor;}
    public ClienteDepartamento getClienteDepartamento(){return clienteDepartamento;} public void setClienteDepartamento(ClienteDepartamento clienteDepartamento){this.clienteDepartamento=clienteDepartamento;}
    public Usuario getUsuario(){return usuario;} public void setUsuario(Usuario usuario){this.usuario=usuario;}
    public String getTipoMovimento(){return tipoMovimento;} public void setTipoMovimento(String tipoMovimento){this.tipoMovimento=tipoMovimento;}
    public BigDecimal getQuantidade(){return quantidade;} public void setQuantidade(BigDecimal quantidade){this.quantidade=quantidade;}
    public BigDecimal getValorUnitario(){return valorUnitario;} public void setValorUnitario(BigDecimal valorUnitario){this.valorUnitario=valorUnitario;}
    public BigDecimal getValorTotal(){return valorTotal;} public void setValorTotal(BigDecimal valorTotal){this.valorTotal=valorTotal;}
    public LocalDateTime getDataMovimento(){return dataMovimento;} public void setDataMovimento(LocalDateTime dataMovimento){this.dataMovimento=dataMovimento;}
    public String getObservacao(){return observacao;} public void setObservacao(String observacao){this.observacao=observacao;}
}
