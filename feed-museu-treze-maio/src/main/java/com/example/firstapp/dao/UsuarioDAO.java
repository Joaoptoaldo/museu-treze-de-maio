package com.example.firstapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.firstapp.db.Db;
import com.example.firstapp.model.Usuario;

public class UsuarioDAO implements Dao<Usuario> {

    // Spring Security: gera e confere o hash BCrypt das senhas
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public void inserir(Usuario u) throws SQLException {
        if (u.getSenha() == null || u.getSenha().isBlank()) {
            throw new IllegalArgumentException(
                    "A senha é obrigatória para cadastrar um usuário."
            );
        }

        inserir(u, u.getSenha());
    }

    public void inserir(Usuario u, String senhaTexto) throws SQLException {
        final String sql = "INSERT INTO usuario (nome, email, senha, perfil, ativo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getNome());
            ps.setString(2, u.getEmail());
            ps.setString(3, encoder.encode(senhaTexto));
            ps.setString(4, u.getPerfil());
            ps.setBoolean(5, u.isAtivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) u.setId(rs.getInt(1));
            }
        }
    }

    @Override
    public void atualizar(Usuario u) throws SQLException {
        if (u.getId() == null) throw new SQLException("ID nulo para atualizar.");
        final String sql = "UPDATE usuario SET nome=?, email=?, perfil=?, ativo=? WHERE id=?";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNome());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPerfil());
            ps.setBoolean(4, u.isAtivo());
            ps.setInt(5, u.getId());
            ps.executeUpdate();
        }
    }

    public void alterarSenha(int id, String senhaTexto) throws SQLException {
        final String sql = "UPDATE usuario SET senha=? WHERE id=?";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, encoder.encode(senhaTexto));
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public Usuario login(String email, String senhaTexto) throws SQLException {
        final String sql = "SELECT id, nome, email, senha, perfil, ativo FROM usuario WHERE email=?";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = map(rs);
                    if (encoder.matches(senhaTexto, u.getSenha())) return u;
                }
            }
        }
        return null;
    }

    @Override
    public void excluir(int id) throws SQLException {
        final String sql = "DELETE FROM usuario WHERE id=?";

        try (Connection conn = Db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Usuario> listar() throws SQLException {
        final String sql = "SELECT id, nome, email, senha, perfil, ativo FROM usuario ORDER BY id DESC";
        List<Usuario> lista = new ArrayList<>();
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        }
        return lista;
    }

    // Cria o administrador via código, caso ainda não exista nenhum usuário
    public void criarAdminPadrao() throws SQLException {
        final String sql = "SELECT COUNT(*) FROM usuario";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next() && rs.getInt(1) > 0) return;
        }
        Usuario admin = new Usuario(null, "Administrador", "admin@museu.com", null, "ADMIN", true);
        inserir(admin, "admin123");
    }

    private Usuario map(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("senha"),
                rs.getString("perfil"),
                rs.getBoolean("ativo")
        );
    }

    public void cadastrarLeitor(String nome, String email, String senhaTexto)
            throws SQLException {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("E-mail é obrigatório.");
        }

        if (senhaTexto == null || senhaTexto.length() < 6) {
            throw new IllegalArgumentException(
                    "Senha deve ter pelo menos 6 caracteres."
            );
        }

        final String sql = """
                INSERT INTO usuario (nome, email, senha, perfil, ativo)
                VALUES (?, ?, ?, 'LEITOR', TRUE)
                """;

        try (Connection conn = Db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome.trim());
            ps.setString(2, email.trim());
            ps.setString(3, encoder.encode(senhaTexto));

            ps.executeUpdate();
        }
    }
}
