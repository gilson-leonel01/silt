package silt.service;
import silt.dao.UsuarioDAO; import silt.model.Usuario; import silt.util.Session;
public class AuthService { private final UsuarioDAO dao=new UsuarioDAO(); public boolean login(String username,String senha){ if(username==null||username.isBlank())throw new IllegalArgumentException("Informe o nome de utilizador."); if(senha==null||senha.isBlank())throw new IllegalArgumentException("Informe a senha."); Usuario u=dao.autenticar(username,senha); if(u==null)return false; Session.setUsuarioLogado(u); return true; } }
