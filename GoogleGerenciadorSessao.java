package Google;

import Produto.GerenciadorSessao;

public class GoogleGerenciadorSessao implements GerenciadorSessao {
    public void iniciarSessao(String usuario) {
        System.out.println("[GOOGLE] Sessão iniciada para: " + usuario);
    }
}
