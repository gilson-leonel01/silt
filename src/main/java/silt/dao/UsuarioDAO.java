package silt.dao;
import silt.database.ConnectionFactory; import silt.model.Usuario; import java.sql.*;
public class UsuarioDAO {
    public Usuario autenticar(String username, String senha){
        String sql="SELECT id_usuario,nome,username,senha,perfil,estado FROM usuarios WHERE username=? AND senha=? AND estado='ATIVO'";
        try(Connection conn=ConnectionFactory.getConnection(); PreparedStatement stmt=conn.prepareStatement(sql)){
            stmt.setString(1,username); stmt.setString(2,senha); ResultSet rs=stmt.executeQuery();
            if(rs.next()){ Usuario u=new Usuario(); u.setIdUsuario(rs.getInt("id_usuario")); u.setNome(rs.getString("nome")); u.setUsername(rs.getString("username")); u.setSenha(rs.getString("senha")); u.setPerfil(rs.getString("perfil")); u.setEstado(rs.getString("estado")); return u; }
            return null;
        }catch(SQLException e){ throw new RuntimeException("Erro ao autenticar utilizador: "+e.getMessage(),e); }
    }
}
