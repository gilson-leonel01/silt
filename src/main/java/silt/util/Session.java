package silt.util;

import silt.model.Usuario;

public class Session {
    private static Usuario usuarioLogado;
    private Session() {}
    public static Usuario getUsuarioLogado() { return usuarioLogado; }
    public static void setUsuarioLogado(Usuario usuario) { usuarioLogado = usuario; }
    public static boolean isLogado() { return usuarioLogado != null; }
    public static void encerrarSessao() { usuarioLogado = null; }
}
