package Produto;

public interface LoginFactory {
    Autenticador criarAutenticador();
    BuscadorPerfil criarBuscadorPerfil();
    GerenciadorSessao criarGerenciadorSessao();
}