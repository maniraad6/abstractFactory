package Google;

import Produto.BuscadorPerfil;

public class GoogleBuscadorPerfil implements BuscadorPerfil {
    public String buscarPerfil(String credencial) {
        System.out.println("[GOOGLE] Buscando perfil na conta Google...");
        return "usuario_google@gmail.com";
    }
}