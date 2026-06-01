import Produto.LoginFactory;
import Produto.Autenticador;
import Produto.BuscadorPerfil;
import Produto.GerenciadorSessao;
import Google.GoogleFactory;
import Facebook.FacebookFactory;

public class Main {

    static void fazerLogin(LoginFactory factory, String credencial) {
        Autenticador auth = factory.criarAutenticador();
        BuscadorPerfil buscador = factory.criarBuscadorPerfil();
        GerenciadorSessao sessao = factory.criarGerenciadorSessao();

        boolean autenticado = auth.autenticar(credencial);

        if (autenticado) {
            String perfil = buscador.buscarPerfil(credencial);
            sessao.iniciarSessao(perfil);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== LOGIN COM GOOGLE ===");
        fazerLogin(new GoogleFactory(), "token_google_123");

        System.out.println();

        System.out.println("=== LOGIN COM FACEBOOK ===");
        fazerLogin(new FacebookFactory(), "token_facebook_456");
    }
}