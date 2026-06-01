
// FacebookFactory.java
package Facebook;

import Produto.Autenticador;
import Produto.BuscadorPerfil;
import Produto.GerenciadorSessao;
import Produto.LoginFactory;

public class FacebookFactory implements LoginFactory {
    public Autenticador criarAutenticador() {
        return new FacebookAutenticador();
    }
    public BuscadorPerfil criarBuscadorPerfil() {
        return new FacebookBuscadorPerfil();
    }
    public GerenciadorSessao criarGerenciadorSessao() {
        return new FacebookGerenciadorSessao();
    }
}
