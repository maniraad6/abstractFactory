
// FacebookGerenciadorSessao.java
package Facebook;

import Produto.GerenciadorSessao;

public class FacebookGerenciadorSessao implements GerenciadorSessao {
    public void iniciarSessao(String usuario) {
        System.out.println("[FACEBOOK] Sessão iniciada para: " + usuario);
    }
}
