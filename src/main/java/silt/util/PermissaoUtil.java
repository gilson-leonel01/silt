package silt.util;

public class PermissaoUtil {
    private PermissaoUtil() {}
    public static boolean isAdministrador() { return Session.getUsuarioLogado() != null && "ADMINISTRADOR".equals(Session.getUsuarioLogado().getPerfil()); }
    public static boolean isOperadorLogistica() { return Session.getUsuarioLogado() != null && "OPERADOR_LOGISTICA".equals(Session.getUsuarioLogado().getPerfil()); }
    public static boolean isTesoureiro() { return Session.getUsuarioLogado() != null && "TESOUREIRO".equals(Session.getUsuarioLogado().getPerfil()); }
    public static boolean podeAcessarProdutos() { return isAdministrador() || isOperadorLogistica(); }
    public static boolean podeAcessarFornecedores() { return isAdministrador() || isOperadorLogistica(); }
    public static boolean podeAcessarClientesDepartamentos() { return isAdministrador() || isOperadorLogistica() || isTesoureiro(); }
    public static boolean podeAcessarStock() { return isAdministrador() || isOperadorLogistica(); }
    public static boolean podeAcessarTesouraria() { return isAdministrador() || isTesoureiro(); }
    public static boolean podeAcessarRelatorios() { return isAdministrador() || isOperadorLogistica() || isTesoureiro(); }
}
