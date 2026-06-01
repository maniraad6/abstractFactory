package Google;

import Produto.Autenticador;
import Produto.BuscadorPerfil;
import Produto.GerenciadorSessao;
import Produto.LoginFactory;

public class GoogleFactory implements LoginFactory {

    public Autenticador criarAutenticador() {
        return new GoogleAutenticador();
    }

    public BuscadorPerfil criarBuscadorPerfil() {
        return new GoogleBuscadorPerfil();
    }

    public GerenciadorSessao criarGerenciadorSessao() {
        return new GoogleGerenciadorSessao();
    }
}