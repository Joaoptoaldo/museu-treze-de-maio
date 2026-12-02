package com.example.firstapp.util;

import com.example.firstapp.model.Usuario;

// Guarda o usuário autenticado durante a execução da aplicação.
public final class Sessao {

    private static Usuario usuarioLogado;

    private Sessao() {
        // Impede a instanciação desta classe utilitária.
    }

    public static Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    public static void setUsuarioLogado(Usuario usuario) {
        usuarioLogado = usuario;
    }

    public static void logout() {
        usuarioLogado = null;
    }
}

