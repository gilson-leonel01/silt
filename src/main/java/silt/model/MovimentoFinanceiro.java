package silt.model;
import java.math.BigDecimal; import java.time.LocalDateTime;
public class MovimentoFinanceiro {
    private int idMovimentoFinanceiro; private CategoriaFinanceira categoria; private Usuario usuario; private String tipo; private BigDecimal valor; private String formaPagamento; private String entidade; private String descricao; private String origemReferencia; private LocalDateTime dataMovimento;
    public int getIdMovimentoFinanceiro(){return idMovimentoFinanceiro;} public void setIdMovimentoFinanceiro(int idMovimentoFinanceiro){this.idMovimentoFinanceiro=idMovimentoFinanceiro;}
    public CategoriaFinanceira getCategoria(){return categoria;} public void setCategoria(CategoriaFinanceira categoria){this.categoria=categoria;}
    public Usuario getUsuario(){return usuario;} public void setUsuario(Usuario usuario){this.usuario=usuario;}
    public String getTipo(){return tipo;} public void setTipo(String tipo){this.tipo=tipo;}
    public BigDecimal getValor(){return valor;} public void setValor(BigDecimal valor){this.valor=valor;}
    public String getFormaPagamento(){return formaPagamento;} public void setFormaPagamento(String formaPagamento){this.formaPagamento=formaPagamento;}
    public String getEntidade(){return entidade;} public void setEntidade(String entidade){this.entidade=entidade;}
    public String getDescricao(){return descricao;} public void setDescricao(String descricao){this.descricao=descricao;}
    public String getOrigemReferencia(){return origemReferencia;} public void setOrigemReferencia(String origemReferencia){this.origemReferencia=origemReferencia;}
    public LocalDateTime getDataMovimento(){return dataMovimento;} public void setDataMovimento(LocalDateTime dataMovimento){this.dataMovimento=dataMovimento;}
}
